package com.roy.workermanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roy.workermanagement.model.Designation;

public interface DesignationRepository extends JpaRepository<Designation, Long>{
	
	Optional<Designation> findByDesignationCode(String designationCode);
	
	boolean existsByDesignationCode(String designationCode);

}
