package com.roy.workermanagement.controller;

import com.roy.workermanagement.model.Designation;
import com.roy.workermanagement.repository.AttendanceRepository;
import com.roy.workermanagement.repository.DesignationRepository;
import com.roy.workermanagement.repository.WorkerRepository;
import com.roy.workermanagement.service.AttendanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.*;

@Controller
public class DashboardController {

    private final WorkerRepository workerRepository;
    private final DesignationRepository designationRepository;
    private final AttendanceRepository attendanceRepository;
    private final AttendanceService attendanceService;

    public DashboardController(WorkerRepository workerRepository,
                               DesignationRepository designationRepository,
                               AttendanceRepository attendanceRepository,
                               AttendanceService attendanceService) {
        this.workerRepository = workerRepository;
        this.designationRepository = designationRepository;
        this.attendanceRepository = attendanceRepository;
        this.attendanceService = attendanceService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        LocalDate today = LocalDate.now();
        long totalWorkers = workerRepository.count();
        long activeWorkers = workerRepository.countByActiveTrue();
        long inactiveWorkers = workerRepository.countByActiveFalse();
        long presentToday = attendanceService.countPresentOnDate(today);
        long onLeaveToday = attendanceService.countOnLeaveOnDate(today);
        long absentToday = Math.max(0, activeWorkers - presentToday);
        long attendancePct = activeWorkers > 0 ? Math.round((presentToday * 100.0) / activeWorkers) : 0;

        List<Designation> designations = designationRepository.findAll();
        String topDesignation = designations.stream()
                .max(Comparator.comparingLong(d -> workerRepository.countByDesignationId(d.getId())))
                .map(d -> d.getDesignationName() + " (" + workerRepository.countByDesignationId(d.getId()) + ")")
                .orElse("N/A");

        List<Map<String, Object>> designationStats = new ArrayList<>();
        for (Designation d : designations) {
            long total = workerRepository.countByDesignationId(d.getId());
            long present = attendanceRepository.countByWorkerDesignationIdAndAttendanceDateAndStatus(d.getId(), today, "PRESENT")
                         + attendanceRepository.countByWorkerDesignationIdAndAttendanceDateAndStatus(d.getId(), today, "HALF_DAY");
            Map<String, Object> row = new HashMap<>();
            row.put("name", d.getDesignationName());
            row.put("totalCount", total);
            row.put("presentCount", present);
            designationStats.add(row);
        }

        model.addAttribute("totalWorkers", totalWorkers);
        model.addAttribute("activeWorkers", activeWorkers);
        model.addAttribute("inactiveWorkers", inactiveWorkers);
        model.addAttribute("totalDesignations", designations.size());
        model.addAttribute("topDesignation", topDesignation);
        model.addAttribute("presentToday", presentToday);
        model.addAttribute("absentToday", absentToday);
        model.addAttribute("attendancePct", attendancePct);
        model.addAttribute("pendingRequests", onLeaveToday + workerRepository.countByDesignationId(null));
        model.addAttribute("designationStats", designationStats);
        model.addAttribute("recentWorkers", workerRepository.findTop5ByOrderByIdDesc());

        return "dashboard";
    }
}
