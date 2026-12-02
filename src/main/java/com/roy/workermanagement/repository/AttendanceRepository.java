package com.roy.workermanagement.repository;

import com.roy.workermanagement.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByAttendanceDate(LocalDate attendanceDate);
    Optional<Attendance> findByWorkerIdAndAttendanceDate(Long workerId, LocalDate attendanceDate);
    long countByAttendanceDateAndStatus(LocalDate attendanceDate, String status);
    long countByWorkerDesignationIdAndAttendanceDateAndStatus(Long designationId, LocalDate attendanceDate, String status);
    long countByWorkerIdAndStatusAndAttendanceDateBetween(Long workerId, String status, LocalDate start, LocalDate end);
}
