package com.loan.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;

import com.loan.dto.EmiScheduleRowResponse;
import com.loan.entity.LoanEmiSchedule;
import com.loan.repository.LoanEmiScheduleRepository;

@RestController
@RequestMapping("/loan")
public class LoanScheduleController {

	private final LoanEmiScheduleRepository loanEmiScheduleRepository;

    public LoanScheduleController(LoanEmiScheduleRepository loanEmiScheduleRepository) {
        this.loanEmiScheduleRepository = loanEmiScheduleRepository;
    }

    // ✅ GET /loan/{loanId}/schedule
//    http://localhost:8084/loan/2/schedule
    @GetMapping("/{loanId}/schedule")
    public List<EmiScheduleRowResponse> getSchedule(@PathVariable Long loanId) {

        List<LoanEmiSchedule> rows = loanEmiScheduleRepository.findByLoanIdOrderByEmiNoAsc(loanId);

        return rows.stream().map(r -> {
            EmiScheduleRowResponse dto = new EmiScheduleRowResponse();
            dto.setEmiNo(r.getEmiNo());
            dto.setDueDate(r.getDueDate());
            dto.setEmiAmount(r.getEmiAmount());
            dto.setPrincipalComponent(r.getPrincipalComponent());
            dto.setInterestComponent(r.getInterestComponent());
            dto.setStatus(r.getStatus());
            return dto;
        }).collect(Collectors.toList());
    }
}
