package com.roy.workermanagement.dto;

import java.math.BigDecimal;

public class PayrollSummaryDTO {

    private Long workerId;
    private String workerCode;
    private String fullName;
    private String designationName;
    private BigDecimal dailyWage;
    private long presentDays;
    private long halfDays;
    private long leaveDays;
    private long absentDays;
    private BigDecimal totalPayable;

    // Getters & Setters
    public Long getWorkerId() { return workerId; }
    public void setWorkerId(Long workerId) { this.workerId = workerId; }

    public String getWorkerCode() { return workerCode; }
    public void setWorkerCode(String workerCode) { this.workerCode = workerCode; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDesignationName() { return designationName; }
    public void setDesignationName(String designationName) { this.designationName = designationName; }

    public BigDecimal getDailyWage() { return dailyWage; }
    public void setDailyWage(BigDecimal dailyWage) { this.dailyWage = dailyWage; }

    public long getPresentDays() { return presentDays; }
    public void setPresentDays(long presentDays) { this.presentDays = presentDays; }

    public long getHalfDays() { return halfDays; }
    public void setHalfDays(long halfDays) { this.halfDays = halfDays; }

    public long getLeaveDays() { return leaveDays; }
    public void setLeaveDays(long leaveDays) { this.leaveDays = leaveDays; }

    public long getAbsentDays() { return absentDays; }
    public void setAbsentDays(long absentDays) { this.absentDays = absentDays; }

    public BigDecimal getTotalPayable() { return totalPayable; }
    public void setTotalPayable(BigDecimal totalPayable) { this.totalPayable = totalPayable; }
}
