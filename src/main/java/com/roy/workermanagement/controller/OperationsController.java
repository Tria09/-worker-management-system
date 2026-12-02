package com.roy.workermanagement.controller;

import com.roy.workermanagement.model.Worker;
import com.roy.workermanagement.repository.WorkerRepository;
import com.roy.workermanagement.service.AttendanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/operations")
public class OperationsController {

    private final WorkerRepository workerRepository;
    private final AttendanceService attendanceService;

    public OperationsController(WorkerRepository workerRepository, AttendanceService attendanceService) {
        this.workerRepository = workerRepository;
        this.attendanceService = attendanceService;
    }

    @GetMapping
    public String showOperations(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            Model model) {

        LocalDate selectedDate = (date != null) ? date : LocalDate.now();
        List<Worker> activeWorkers = workerRepository.findAll().stream()
                .filter(Worker::isActive)
                .collect(Collectors.toList());

        long presentCount = attendanceService.countPresentOnDate(selectedDate);
        long onLeaveCount = attendanceService.countOnLeaveOnDate(selectedDate);

        model.addAttribute("selectedDate", selectedDate);
        model.addAttribute("workers", activeWorkers);
        model.addAttribute("attendanceMap", attendanceService.getAttendanceMapForDate(selectedDate));
        model.addAttribute("presentCount", presentCount);
        model.addAttribute("onLeaveCount", onLeaveCount);
        model.addAttribute("totalActive", activeWorkers.size());

        return "operations";
    }

    @PostMapping("/mark")
    public String markWorkerAttendance(
            @RequestParam Long workerId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @RequestParam String status,
            @RequestParam(required = false) String remarks) {

        attendanceService.markAttendance(workerId, date, status, remarks);
        return "redirect:/operations?date=" + date;
    }
}
