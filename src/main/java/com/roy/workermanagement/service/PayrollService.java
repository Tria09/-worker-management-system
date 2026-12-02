package com.roy.workermanagement.service;

import com.roy.workermanagement.dto.PayrollSummaryDTO;
import java.time.YearMonth;
import java.util.List;

public interface PayrollService {
    List<PayrollSummaryDTO> generateMonthlyPayroll(YearMonth yearMonth);
}
