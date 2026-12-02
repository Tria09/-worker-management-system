package com.roy.workermanagement.service;

import com.roy.workermanagement.model.Attendance;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface AttendanceService {
    Map<Long, Attendance> getAttendanceMapForDate(LocalDate date);
    void markAttendance(Long workerId, LocalDate date, String status, String remarks);
    long countPresentOnDate(LocalDate date);
    long countOnLeaveOnDate(LocalDate date);
}
