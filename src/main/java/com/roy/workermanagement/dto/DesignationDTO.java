package com.roy.workermanagement.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;



public class DesignationDTO {
	
	
	private Long id;

    @NotBlank(message = "Designation name is required")
    @Size(max = 150, message = "Max 150 characters are allowed")
    private String designationName;

    @NotBlank(message = "Designation code is required")
    private String designationCode;

    @NotBlank(message = "Shift duration is required")
    private String shiftDuration;

    private boolean active = true;

    @NotNull(message = "Daily wage is required")
    @Positive(message = "Daily wage must be greater than zero")
    private BigDecimal dailyWage;

    @Size(max = 500, message = "Max 500 characters are allowed")
    private String description;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDesignationName() { return designationName; }
    public void setDesignationName(String designationName) { this.designationName = designationName; }

    public String getDesignationCode() { return designationCode; }
    public void setDesignationCode(String designationCode) { this.designationCode = designationCode; }

    public String getShiftDuration() { return shiftDuration; }
    public void setShiftDuration(String shiftDuration) { this.shiftDuration = shiftDuration; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public BigDecimal getDailyWage() { return dailyWage; }
    public void setDailyWage(BigDecimal dailyWage) { this.dailyWage = dailyWage; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

		


}
