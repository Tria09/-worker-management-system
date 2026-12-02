package com.roy.workermanagement.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class WorkerDTO {

	
	 private Long id;

	    @NotBlank(message = "Worker code is required")
	    private String workerCode;

	    @NotBlank(message = "Full name is required")
	    @Size(max = 150, message = "Max 150 characters are allowed")
	    private String fullName;

	    @NotBlank(message = "Mobile number is required")
	    @Pattern(regexp = "^[0-9]{10}$", message = "Enter a valid 10-digit mobile number")
	    private String phone;

	    @Email(message = "Enter a valid email address")
	    private String email;

	    @NotNull(message = "Please select a designation")
	    private Long designationId;

	    private String siteLocation;

	    @NotBlank(message = "Shift is required")
	    private String shift;

	    @DateTimeFormat(pattern = "yyyy-MM-dd")
	    private LocalDate joiningDate;

	    @Size(max = 500, message = "Max 500 characters are allowed")
	    private String address;

	    private boolean active = true;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getWorkerCode() {
			return workerCode;
		}

		public void setWorkerCode(String workerCode) {
			this.workerCode = workerCode;
		}

		public String getFullName() {
			return fullName;
		}

		public void setFullName(String fullName) {
			this.fullName = fullName;
		}

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Long getDesignationId() {
			return designationId;
		}

		public void setDesignationId(Long designationId) {
			this.designationId = designationId;
		}

		public String getSiteLocation() {
			return siteLocation;
		}

		public void setSiteLocation(String siteLocation) {
			this.siteLocation = siteLocation;
		}

		public String getShift() {
			return shift;
		}

		public void setShift(String shift) {
			this.shift = shift;
		}

		public LocalDate getJoiningDate() {
			return joiningDate;
		}

		public void setJoiningDate(LocalDate joiningDate) {
			this.joiningDate = joiningDate;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public boolean isActive() {
			return active;
		}

		public void setActive(boolean active) {
			this.active = active;
		}

	
	
}
