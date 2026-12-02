package com.roy.workermanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.roy.workermanagement.dto.WorkerDTO;
import com.roy.workermanagement.service.DesignationService;
import com.roy.workermanagement.service.WorkerService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/workers")
public class WorkerController {
	
	 private final WorkerService workerService;
	    private final DesignationService designationService;

	    public WorkerController(WorkerService workerService, DesignationService designationService) {
	        this.workerService = workerService;
	        this.designationService = designationService;
	    }

	    @GetMapping
	    public String listWorkers(Model model) {
	        model.addAttribute("workers", workerService.getAllWorkers());
	        model.addAttribute("designations", designationService.getAllDesignations());
	        model.addAttribute("workerDTO", new WorkerDTO());
	        return "worker";
	    }

	    @GetMapping("/edit/{id}")
	    public String editWorker(@PathVariable Long id, Model model) {
	        model.addAttribute("workers", workerService.getAllWorkers());
	        model.addAttribute("designations", designationService.getAllDesignations());
	        model.addAttribute("workerDTO", workerService.getWorkerById(id));
	        return "worker";
	    }

	    @PostMapping("/save")
	    public String saveWorker(@Valid @ModelAttribute("workerDTO") WorkerDTO dto,
	                             BindingResult result,
	                             Model model) {
	        if (workerService.isWorkerCodeDuplicate(dto.getWorkerCode(), dto.getId())) {
	            result.rejectValue("workerCode", "error.workerDTO", "Worker code already exists");
	        }
	        if (workerService.isPhoneDuplicate(dto.getPhone(), dto.getId())) {
	            result.rejectValue("phone", "error.workerDTO", "Mobile number already registered");
	        }

	        if (result.hasErrors()) {
	            model.addAttribute("workers", workerService.getAllWorkers());
	            model.addAttribute("designations", designationService.getAllDesignations());
	            return "worker";
	        }

	        workerService.saveWorker(dto);
	        return "redirect:/workers";
	    }

	    @PostMapping("/delete/{id}")
	    public String deleteWorker(@PathVariable Long id) {
	        workerService.deleteWorker(id);
	        return "redirect:/workers";
	    }

}
