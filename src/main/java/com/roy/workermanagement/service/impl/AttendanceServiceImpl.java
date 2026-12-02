package com.roy.workermanagement.service.impl;

import com.roy.workermanagement.model.Attendance;
import com.roy.workermanagement.model.Worker;
import com.roy.workermanagement.repository.AttendanceRepository;
import com.roy.workermanagement.repository.WorkerRepository;
import com.roy.workermanagement.service.AttendanceService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final WorkerRepository workerRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository, WorkerRepository workerRepository) {
        this.attendanceRepository = attendanceRepository;
        this.workerRepository = workerRepository;
    }

    @Override
    public Map<Long, Attendance> getAttendanceMapForDate(LocalDate date) {
        List<Attendance> records = attendanceRepository.findByAttendanceDate(date);
        Map<Long, Attendance> map = new HashMap<>();
        for (Attendance a : records) {
            if (a.getWorker() != null) {
                map.put(a.getWorker().getId(), a);
            }
        }
        return map;
    }

    @Override
    public void markAttendance(Long workerId, LocalDate date, String status, String remarks) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid worker ID: " + workerId));

        Attendance attendance = attendanceRepository
                .findByWorkerIdAndAttendanceDate(workerId, date)
                .orElse(new Attendance());

        attendance.setWorker(worker);
        attendance.setAttendanceDate(date);
        attendance.setStatus(status);
        attendance.setRemarks(remarks);

        if ("PRESENT".equals(status) || "HALF_DAY".equals(status)) {
            if (attendance.getCheckInTime() == null) {
                attendance.setCheckInTime(LocalTime.now());
            }
        } else {
            attendance.setCheckInTime(null);
        }

        attendanceRepository.save(attendance);
    }

    @Override
    public long countPresentOnDate(LocalDate date) {
        return attendanceRepository.countByAttendanceDateAndStatus(date, "PRESENT")
             + attendanceRepository.countByAttendanceDateAndStatus(date, "HALF_DAY");
    }

    @Override
    public long countOnLeaveOnDate(LocalDate date) {
        return attendanceRepository.countByAttendanceDateAndStatus(date, "ON_LEAVE");
    }
}
