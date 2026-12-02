package com.roy.workermanagement.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "attendance", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"worker_id", "attendance_date"})
})
public class Attendance {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "worker_id", nullable = false)
	    private Worker worker;

	    @Column(name = "attendance_date", nullable = false)
	    private LocalDate attendanceDate;

	    @Column(nullable = false)
	    private String status; // PRESENT, ABSENT, ON_LEAVE, HALF_DAY

	    private LocalTime checkInTime;

	    private String remarks;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Worker getWorker() {
			return worker;
		}

		public void setWorker(Worker worker) {
			this.worker = worker;
		}

		public LocalDate getAttendanceDate() {
			return attendanceDate;
		}

		public void setAttendanceDate(LocalDate attendanceDate) {
			this.attendanceDate = attendanceDate;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public LocalTime getCheckInTime() {
			return checkInTime;
		}

		public void setCheckInTime(LocalTime checkInTime) {
			this.checkInTime = checkInTime;
		}

		public String getRemarks() {
			return remarks;
		}

		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}

}
