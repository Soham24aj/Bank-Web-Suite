package com.bank.service;

import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.dao.*;
import com.bank.entity.*;
import com.bank.repo.*;



@Service
public class TransactionService {

	
	private final TransactionRepository transactionRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final TransferDetailRepository transferDetailsRepository;

    

    public TransactionService(TransactionRepository transactionRepository,
                              LedgerEntryRepository ledgerEntryRepository,
                              TransferDetailRepository transferDetailRepository) {
        this.transactionRepository = transactionRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.transferDetailsRepository =transferDetailRepository;
    }


    @Transactional
    public DepositResponse deposit(DepositRequest req) {

    	// 1) Idempotency check (prevents double credit)
        if (transactionRepository.existsByTxnRef(req.getTxnRef())) {

            Transaction existing = transactionRepository.findByTxnRef(req.getTxnRef())
                    .orElseThrow(() -> new RuntimeException("TxnRef exists but record not found"));

            BigDecimal bal = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getAccountId())
                    .stream()
                    .findFirst()
                    .map(LedgerEntry::getBalanceAfter)
                    .orElse(BigDecimal.ZERO);

            String istExisting = ZonedDateTime
                    .ofInstant(existing.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                    .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

            DepositResponse resp = new DepositResponse();
            resp.setTxnId(existing.getTxnId());
            resp.setTxnRef(existing.getTxnRef());
            resp.setAccountId(existing.getAccountId());
            resp.setAmount(existing.getAmount());
            resp.setBalanceAfter(bal);
            resp.setStatus(existing.getStatus().name());
            resp.setCreatedAt(existing.getCreatedAt());
            resp.setCreatedAtIst(istExisting);

            return resp;
        }

        // 2) Find current balance
        BigDecimal currentBalance = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getAccountId())
                .stream()
                .findFirst()
                .map(LedgerEntry::getBalanceAfter)
                .orElse(BigDecimal.ZERO);

        // 3) Compute new balance
        BigDecimal newBalance = currentBalance.add(req.getAmount());

        // 4) Create Transaction row
        Transaction txn = new Transaction();
        txn.setTxnRef(req.getTxnRef());
        txn.setAccountId(req.getAccountId());
        txn.setTxnType(TxnType.DEPOSIT);
        txn.setAmount(req.getAmount());
        txn.setStatus(TxnStatus.SUCCESS);
        txn.setTxnMode(TxnMode.valueOf(req.getTxnMode().toUpperCase()));
        txn.setDescription(req.getDescription());

        Transaction savedTxn = transactionRepository.save(txn);

        String ist = ZonedDateTime
                .ofInstant(savedTxn.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

        // 5) Create Ledger entry row
        LedgerEntry le = new LedgerEntry();
        le.setTxnId(savedTxn.getTxnId());
        le.setAccountId(req.getAccountId());
        le.setEntryType(EntryType.CREDIT);
        le.setAmount(req.getAmount());
        le.setBalanceAfter(newBalance);

        ledgerEntryRepository.save(le);

        // 6) Return response
        DepositResponse resp = new DepositResponse();
        resp.setTxnId(savedTxn.getTxnId());
        resp.setTxnRef(savedTxn.getTxnRef());
        resp.setAccountId(savedTxn.getAccountId());
        resp.setAmount(savedTxn.getAmount());
        resp.setBalanceAfter(newBalance);
        resp.setStatus(savedTxn.getStatus().name());
        resp.setCreatedAt(savedTxn.getCreatedAt());
        resp.setCreatedAtIst(ist);

        return resp;
    }
    
    
    // withdraw
    
    @Transactional
    public WithdrawResponse withdraw(WithdrawRequest req) {

        // 1) Idempotency check: if txnRef already processed, return same result
        if (transactionRepository.existsByTxnRef(req.getTxnRef())) {

            Transaction existing = transactionRepository.findByTxnRef(req.getTxnRef())
                    .orElseThrow(() -> new RuntimeException("TxnRef exists but record not found"));

            BigDecimal currentBal = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getAccountId())
                    .stream().findFirst()
                    .map(LedgerEntry::getBalanceAfter)
                    .orElse(BigDecimal.ZERO);

            String istExisting = ZonedDateTime
                    .ofInstant(existing.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                    .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

            WithdrawResponse resp = new WithdrawResponse();
            resp.setTxnId(existing.getTxnId());
            resp.setTxnRef(existing.getTxnRef());
            resp.setAccountId(existing.getAccountId());
            resp.setAmount(existing.getAmount());
            resp.setStatus(existing.getStatus().name());
            resp.setCurrentBalance(currentBal);
            resp.setBalanceAfter(currentBal); // safest (we’re returning latest)
            resp.setCreatedAt(existing.getCreatedAt());
            resp.setCreatedAtIst(istExisting);

            return resp;
        }

        // 2) Fetch current balance
        BigDecimal currentBalance = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getAccountId())
                .stream()
                .findFirst()
                .map(LedgerEntry::getBalanceAfter)
                .orElse(BigDecimal.ZERO);

        // 3) If insufficient balance -> create FAILED txn (audit trail), no ledger entry
        if (currentBalance.compareTo(req.getAmount()) < 0) {

            Transaction txn = new Transaction();
            txn.setTxnRef(req.getTxnRef());
            txn.setAccountId(req.getAccountId());
            txn.setTxnType(TxnType.WITHDRAW);
            txn.setAmount(req.getAmount());
            txn.setStatus(TxnStatus.FAILED);
            txn.setTxnMode(TxnMode.valueOf(req.getTxnMode().toUpperCase()));
            txn.setDescription("Insufficient balance. " + (req.getDescription() == null ? "" : req.getDescription()));

            Transaction savedFailed = transactionRepository.save(txn);

            String istFailed = ZonedDateTime
                    .ofInstant(savedFailed.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                    .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

            WithdrawResponse resp = new WithdrawResponse();
            resp.setTxnId(savedFailed.getTxnId());
            resp.setTxnRef(savedFailed.getTxnRef());
            resp.setAccountId(savedFailed.getAccountId());
            resp.setAmount(savedFailed.getAmount());
            resp.setStatus(savedFailed.getStatus().name());
            resp.setCurrentBalance(currentBalance);
            resp.setBalanceAfter(currentBalance); // unchanged
            resp.setCreatedAt(savedFailed.getCreatedAt());
            resp.setCreatedAtIst(istFailed);

            return resp;
        }

        // 4) Compute new balance
        BigDecimal newBalance = currentBalance.subtract(req.getAmount());

        // 5) Save SUCCESS transaction
        Transaction txn = new Transaction();
        txn.setTxnRef(req.getTxnRef());
        txn.setAccountId(req.getAccountId());
        txn.setTxnType(TxnType.WITHDRAW);
        txn.setAmount(req.getAmount());
        txn.setStatus(TxnStatus.SUCCESS);
        txn.setTxnMode(TxnMode.valueOf(req.getTxnMode().toUpperCase()));
        txn.setDescription(req.getDescription());

        Transaction savedTxn = transactionRepository.save(txn);

        // Convert time for UI
        String ist = ZonedDateTime
                .ofInstant(savedTxn.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

        // 6) Save ledger entry (DEBIT)
        LedgerEntry le = new LedgerEntry();
        le.setTxnId(savedTxn.getTxnId());
        le.setAccountId(req.getAccountId());
        le.setEntryType(EntryType.DEBIT);
        le.setAmount(req.getAmount());
        le.setBalanceAfter(newBalance);

        ledgerEntryRepository.save(le);

        // 7) Return response
        WithdrawResponse resp = new WithdrawResponse();
        resp.setTxnId(savedTxn.getTxnId());
        resp.setTxnRef(savedTxn.getTxnRef());
        resp.setAccountId(savedTxn.getAccountId());
        resp.setAmount(savedTxn.getAmount());
        resp.setStatus(savedTxn.getStatus().name());
        resp.setCurrentBalance(currentBalance);
        resp.setBalanceAfter(newBalance);
        resp.setCreatedAt(savedTxn.getCreatedAt());
        resp.setCreatedAtIst(ist);

        return resp;
    }
    
    // transfer
    
    @Transactional
    public TransferResponse transfer(TransferRequest req) {

        // 0) basic sanity: no self-transfer
        if (req.getFromAccountId().equals(req.getToAccountId())) {
            throw new IllegalArgumentException("fromAccountId and toAccountId cannot be same");
        }

        // 1) Idempotency check
        if (transactionRepository.existsByTxnRef(req.getTxnRef())) {

            Transaction existing = transactionRepository.findByTxnRef(req.getTxnRef())
                    .orElseThrow(() -> new RuntimeException("TxnRef exists but record not found"));

            // For idempotency response, return latest balances (simple approach)
            BigDecimal fromBal = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getFromAccountId())
                    .stream().findFirst().map(LedgerEntry::getBalanceAfter).orElse(BigDecimal.ZERO);

            BigDecimal toBal = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getToAccountId())
                    .stream().findFirst().map(LedgerEntry::getBalanceAfter).orElse(BigDecimal.ZERO);

            String istExisting = ZonedDateTime
                    .ofInstant(existing.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                    .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

            TransferResponse resp = new TransferResponse();
            resp.setTxnId(existing.getTxnId());
            resp.setTxnRef(existing.getTxnRef());
            resp.setFromAccountId(req.getFromAccountId());
            resp.setToAccountId(req.getToAccountId());
            resp.setAmount(existing.getAmount());
            resp.setStatus(existing.getStatus().name());
            resp.setFromBalanceAfter(fromBal);
            resp.setToBalanceAfter(toBal);
            resp.setCreatedAt(existing.getCreatedAt());
            resp.setCreatedAtIst(istExisting);

            return resp;
        }

        // 2) Read current balances
        BigDecimal fromBalanceBefore = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getFromAccountId())
                .stream().findFirst().map(LedgerEntry::getBalanceAfter).orElse(BigDecimal.ZERO);

        BigDecimal toBalanceBefore = ledgerEntryRepository.findTopByAccountIdOrderByCreatedAtDesc(req.getToAccountId())
                .stream().findFirst().map(LedgerEntry::getBalanceAfter).orElse(BigDecimal.ZERO);

        // 3) Balance validation (insufficient funds)
        if (fromBalanceBefore.compareTo(req.getAmount()) < 0) {

            // Create FAILED transaction (audit trail)
            Transaction txn = new Transaction();
            txn.setTxnRef(req.getTxnRef());
            txn.setAccountId(req.getFromAccountId());
            txn.setTxnType(TxnType.TRANSFER);
            txn.setAmount(req.getAmount());
            txn.setStatus(TxnStatus.FAILED);
            txn.setTxnMode(TxnMode.valueOf(req.getTxnMode().toUpperCase()));
            txn.setDescription("Insufficient balance. " + (req.getDescription() == null ? "" : req.getDescription()));

            Transaction savedFailed = transactionRepository.save(txn);

            // Store transfer_details even if failed? (optional)
            // For CDAC, we can store it to keep full record.
            TransferDetail td = new TransferDetail();
            td.setTxnId(savedFailed.getTxnId());
            td.setFromAccountId(req.getFromAccountId());
            td.setToAccountNumber(String.valueOf(req.getToAccountId())); // internal demo
            td.setToIfsc("INTERNAL");
            td.setRemarks(req.getRemarks());
            transferDetailsRepository.save(td);

            String istFailed = ZonedDateTime
                    .ofInstant(savedFailed.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                    .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

            TransferResponse resp = new TransferResponse();
            resp.setTxnId(savedFailed.getTxnId());
            resp.setTxnRef(savedFailed.getTxnRef());
            resp.setFromAccountId(req.getFromAccountId());
            resp.setToAccountId(req.getToAccountId());
            resp.setAmount(req.getAmount());
            resp.setStatus(savedFailed.getStatus().name());
            resp.setFromBalanceBefore(fromBalanceBefore);
            resp.setFromBalanceAfter(fromBalanceBefore);
            resp.setToBalanceBefore(toBalanceBefore);
            resp.setToBalanceAfter(toBalanceBefore);
            resp.setCreatedAt(savedFailed.getCreatedAt());
            resp.setCreatedAtIst(istFailed);

            return resp;
        }

        // 4) Compute new balances
        BigDecimal fromBalanceAfter = fromBalanceBefore.subtract(req.getAmount());
        BigDecimal toBalanceAfter = toBalanceBefore.add(req.getAmount());

        // 5) Create SUCCESS transaction (header)
        Transaction txn = new Transaction();
        txn.setTxnRef(req.getTxnRef());
        txn.setAccountId(req.getFromAccountId());
        txn.setTxnType(TxnType.TRANSFER);
        txn.setAmount(req.getAmount());
        txn.setStatus(TxnStatus.SUCCESS);
        txn.setTxnMode(TxnMode.valueOf(req.getTxnMode().toUpperCase()));
        txn.setDescription(req.getDescription());

        Transaction savedTxn = transactionRepository.save(txn);

        // 6) Save transfer_details (receiver info)
        TransferDetail td = new TransferDetail();
        td.setTxnId(savedTxn.getTxnId());
        td.setFromAccountId(req.getFromAccountId());

        // For internal transfer, we store toAccountId as string (since your schema has to_account_number)
        td.setToAccountNumber(String.valueOf(req.getToAccountId()));
        td.setToIfsc("INTERNAL");
        td.setRemarks(req.getRemarks());

        transferDetailsRepository.save(td);

        // 7) Save ledger entries (double entry bookkeeping)
        // 7a) Sender DEBIT
        LedgerEntry debit = new LedgerEntry();
        debit.setTxnId(savedTxn.getTxnId());
        debit.setAccountId(req.getFromAccountId());
        debit.setEntryType(EntryType.DEBIT);
        debit.setAmount(req.getAmount());
        debit.setBalanceAfter(fromBalanceAfter);
        ledgerEntryRepository.save(debit);

        // 7b) Receiver CREDIT
        LedgerEntry credit = new LedgerEntry();
        credit.setTxnId(savedTxn.getTxnId());
        credit.setAccountId(req.getToAccountId());
        credit.setEntryType(EntryType.CREDIT);
        credit.setAmount(req.getAmount());
        credit.setBalanceAfter(toBalanceAfter);
        ledgerEntryRepository.save(credit);

        // 8) Build response
        String ist = ZonedDateTime
                .ofInstant(savedTxn.getCreatedAt(), ZoneId.of("Asia/Kolkata"))
                .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

        TransferResponse resp = new TransferResponse();
        resp.setTxnId(savedTxn.getTxnId());
        resp.setTxnRef(savedTxn.getTxnRef());
        resp.setFromAccountId(req.getFromAccountId());
        resp.setToAccountId(req.getToAccountId());
        resp.setAmount(req.getAmount());
        resp.setStatus(savedTxn.getStatus().name());
        resp.setFromBalanceBefore(fromBalanceBefore);
        resp.setFromBalanceAfter(fromBalanceAfter);
        resp.setToBalanceBefore(toBalanceBefore);
        resp.setToBalanceAfter(toBalanceAfter);
        resp.setCreatedAt(savedTxn.getCreatedAt());
        resp.setCreatedAtIst(ist);

        return resp;
    }


}
