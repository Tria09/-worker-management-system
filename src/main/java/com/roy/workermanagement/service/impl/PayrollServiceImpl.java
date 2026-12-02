package com.roy.workermanagement.service.impl;

import com.roy.workermanagement.dto.PayrollSummaryDTO;
import com.roy.workermanagement.model.Worker;
import com.roy.workermanagement.repository.AttendanceRepository;
import com.roy.workermanagement.repository.WorkerRepository;
import com.roy.workermanagement.service.PayrollService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
public class PayrollServiceImpl implements PayrollService {

    private final WorkerRepository workerRepository;
    private final AttendanceRepository attendanceRepository;

    public PayrollServiceImpl(WorkerRepository workerRepository, AttendanceRepository attendanceRepository) {
        this.workerRepository = workerRepository;
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public List<PayrollSummaryDTO> generateMonthlyPayroll(YearMonth yearMonth) {
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        List<Worker> workers = workerRepository.findAll();
        List<PayrollSummaryDTO> payrollList = new ArrayList<>();

        for (Worker w : workers) {
            long present = attendanceRepository.countByWorkerIdAndStatusAndAttendanceDateBetween(
                    w.getId(), "PRESENT", startDate, endDate);
            long halfDay = attendanceRepository.countByWorkerIdAndStatusAndAttendanceDateBetween(
                    w.getId(), "HALF_DAY", startDate, endDate);
            long leave = attendanceRepository.countByWorkerIdAndStatusAndAttendanceDateBetween(
                    w.getId(), "ON_LEAVE", startDate, endDate);
            long absent = attendanceRepository.countByWorkerIdAndStatusAndAttendanceDateBetween(
                    w.getId(), "ABSENT", startDate, endDate);

            BigDecimal dailyWage = (w.getDesignation() != null && w.getDesignation().getDailyWage() != null)
                    ? w.getDesignation().getDailyWage()
                    : BigDecimal.ZERO;

            BigDecimal fullDayPay = dailyWage.multiply(BigDecimal.valueOf(present));
            BigDecimal halfDayPay = dailyWage.multiply(BigDecimal.valueOf(halfDay))
                    .multiply(BigDecimal.valueOf(0.5));
            BigDecimal totalPayable = fullDayPay.add(halfDayPay).setScale(2, RoundingMode.HALF_UP);

            PayrollSummaryDTO dto = new PayrollSummaryDTO();
            dto.setWorkerId(w.getId());
            dto.setWorkerCode(w.getWorkerCode());
            dto.setFullName(w.getFullName());
            dto.setDesignationName(w.getDesignation() != null ? w.getDesignation().getDesignationName() : "Unassigned");
            dto.setDailyWage(dailyWage);
            dto.setPresentDays(present);
            dto.setHalfDays(halfDay);
            dto.setLeaveDays(leave);
            dto.setAbsentDays(absent);
            dto.setTotalPayable(totalPayable);

            payrollList.add(dto);
        }

        return payrollList;
    }
}
