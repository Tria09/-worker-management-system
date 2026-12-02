package com.roy.workermanagement.repository;

import com.roy.workermanagement.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
    Optional<Worker> findByWorkerCode(String workerCode);
    Optional<Worker> findByPhone(String phone);
    long countByActiveTrue();
    long countByActiveFalse();
    long countByDesignationId(Long designationId);
    long countByDesignationIdAndActiveTrue(Long designationId);
    List<Worker> findTop5ByOrderByIdDesc();
}

