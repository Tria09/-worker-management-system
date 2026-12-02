package com.roy.workermanagement.service;

import java.util.List;

import com.roy.workermanagement.dto.DesignationDTO;
import com.roy.workermanagement.model.Designation;

public interface DesignationService {
	 List<Designation> getAllDesignations();
	    DesignationDTO getDesignationById(Long id);
	    void saveDesignation(DesignationDTO dto);
	    void deleteDesignation(Long id);
	    boolean isCodeDuplicate(String designationCode, Long id);
}
