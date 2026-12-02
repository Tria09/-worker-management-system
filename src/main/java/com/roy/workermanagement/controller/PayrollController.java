package com.roy.workermanagement.controller;

import com.roy.workermanagement.dto.PayrollSummaryDTO;
import com.roy.workermanagement.service.PayrollService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

@Controller
@RequestMapping("/payroll-reports")
public class PayrollController {

    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @GetMapping
    public String showPayrollReport(@RequestParam(required = false) String month, Model model) {
        YearMonth selectedMonth = (month != null && !month.isBlank())
                ? YearMonth.parse(month)
                : YearMonth.now();

        List<PayrollSummaryDTO> payrollList = payrollService.generateMonthlyPayroll(selectedMonth);

        BigDecimal grandTotal = payrollList.stream()
                .map(PayrollSummaryDTO::getTotalPayable)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long totalPresentDays = payrollList.stream()
                .mapToLong(PayrollSummaryDTO::getPresentDays)
                .sum();

        model.addAttribute("selectedMonth", selectedMonth.toString()); // format: yyyy-MM
        model.addAttribute("payrollList", payrollList);
        model.addAttribute("grandTotal", grandTotal);
        model.addAttribute("totalPresentDays", totalPresentDays);

        return "payroll-reports";
    }
}
