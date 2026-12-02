package com.roy.workermanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.roy.workermanagement.dto.DesignationDTO;
import com.roy.workermanagement.service.DesignationService;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/designations") 
public class DesignationController {
	private final DesignationService designationService;

    public DesignationController(DesignationService designationService) {
        this.designationService = designationService;
    }

    @GetMapping
    public String listDesignations(Model model) {
        model.addAttribute("designations", designationService.getAllDesignations());
        model.addAttribute("designationDTO", new DesignationDTO());
        return "designation"; 
    }

    @GetMapping("/edit/{id}")
    public String editDesignation(@PathVariable Long id, Model model) {
        model.addAttribute("designations", designationService.getAllDesignations());
        model.addAttribute("designationDTO", designationService.getDesignationById(id));
        return "designation"; 
    }

    @PostMapping("/save")
    public String saveDesignation(@Valid @ModelAttribute("designationDTO") DesignationDTO dto,
                                  BindingResult result,
                                  Model model) {
        if (designationService.isCodeDuplicate(dto.getDesignationCode(), dto.getId())) {
            result.rejectValue("designationCode", "error.designationDTO", "Designation code already exists");
        }

        if (result.hasErrors()) {
            model.addAttribute("designations", designationService.getAllDesignations());
            return "designation";         }

        designationService.saveDesignation(dto);
        return "redirect:/designations";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteDesignation(@PathVariable Long id) {
        designationService.deleteDesignation(id);
        return "redirect:/designations";
    }

}
