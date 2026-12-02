package com.roy.workermanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.roy.workermanagement.dto.DesignationDTO;
import com.roy.workermanagement.model.Designation;
import com.roy.workermanagement.repository.DesignationRepository;
import com.roy.workermanagement.service.DesignationService;

@Service
public class DesignationServiceImpl implements DesignationService {

    private final DesignationRepository designationRepository;

    public DesignationServiceImpl(DesignationRepository designationRepository) {
        this.designationRepository = designationRepository;
    }

    @Override
    public List<Designation> getAllDesignations() {
        return designationRepository.findAll();
    }

    @Override
    public DesignationDTO getDesignationById(Long id) {
        Designation d = designationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid designation ID: " + id));

        DesignationDTO dto = new DesignationDTO();
        dto.setId(d.getId());
        dto.setDesignationName(d.getDesignationName());
        dto.setDesignationCode(d.getDesignationCode());
        dto.setShiftDuration(d.getShiftDuration());
        dto.setActive(d.isActive());
        dto.setDailyWage(d.getDailyWage());
        dto.setDescription(d.getDescription());
        return dto;
    }

    @Override
    public void saveDesignation(DesignationDTO dto) {
        Designation designation = (dto.getId() != null)
                ? designationRepository.findById(dto.getId()).orElse(new Designation())
                : new Designation();

        designation.setDesignationName(dto.getDesignationName());
        designation.setDesignationCode(dto.getDesignationCode());
        designation.setShiftDuration(dto.getShiftDuration());
        designation.setActive(dto.isActive());
        designation.setDailyWage(dto.getDailyWage());
        designation.setDescription(dto.getDescription());

        designationRepository.save(designation);
    }

    @Override
    public void deleteDesignation(Long id) {
        designationRepository.deleteById(id);
    }

    @Override
    public boolean isCodeDuplicate(String designationCode, Long id) {
        return designationRepository.findByDesignationCode(designationCode)
                .map(existing -> !existing.getId().equals(id))
                .orElse(false);
    }
}