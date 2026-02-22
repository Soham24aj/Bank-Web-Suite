//package com.bank.controller;
//
//import org.springframework.web.bind.annotation.RequestMapping;
//
//import com.bank.entity.LedgerEntry;
//import com.bank.service.StatementService;
//
//import java.time.Instant;
//import java.util.List;
//
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/tx")
//public class StatementController {
//	 private final StatementService statementService;
//
//	    public StatementController(StatementService statementService) {
//	        this.statementService = statementService;
//	    }
//
//	    // http://localhost:8083/tx/mini-statement?accountId=5001&limit=10
//	    @GetMapping("/mini-statement")
//	    public List<LedgerEntry> miniStatement(
//	    		 @RequestParam(name = "accountId") Long accountId,
//	    	        @RequestParam(name = "limit", defaultValue = "10") int limit) {
//
//	        return statementService.getMiniStatement(accountId, limit);
//	    }
//	    
//
////	    @GetMapping("/mini-statement")
////	    public String test() {
////	      return "OK";
////	    }
//	    
////	    @GetMapping("/ping")
////	    public String test() {
////	      return "soham";
////	    }
//	    
//	 
//	 // GET http://localhost:8083/tx/history?accountId=5001&from=2026-01-01T00:00:00Z&to=2026-02-01T00:00:00Z
//	 @GetMapping("/history")
//	 public List<LedgerEntry> history(
//	         @RequestParam(name="accountId") Long accountId,
//	         @RequestParam(name="from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
//	         @RequestParam(name="to")   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to
//	 ) {
//	     return statementService.getHistory(accountId, from, to);
//	 }
//}
//
package com.bank.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.bank.entity.LedgerEntry;
import com.bank.service.StatementService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/tx")
@Validated
public class StatementController {

    private final StatementService statementService;

    public StatementController(StatementService statementService) {
        this.statementService = statementService;
    }

    /**
     * Mini statement
     * Example:
     * GET /tx/mini-statement?accountId=5001&limit=10
     */
    @GetMapping("/mini-statement")
    public List<LedgerEntry> miniStatement(
            @RequestParam @NotNull Long accountId,
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Limit must be at least 1")
            @Max(value = 100, message = "Limit cannot exceed 100")
            int limit) {

        return statementService.getMiniStatement(accountId, limit);
    }

    /**
     * Transaction history
     * Example:
     * GET /tx/history?accountId=5001&from=2026-01-01T00:00:00Z&to=2026-02-01T00:00:00Z
     */
    @GetMapping("/history")
    public List<LedgerEntry> history(
            @RequestParam @NotNull Long accountId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            Instant from,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            Instant to) {

        return statementService.getHistory(accountId, from, to);
    }
}
