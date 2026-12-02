package com.roy.workermanagement.service;

import com.roy.workermanagement.dto.WorkerDTO;
import com.roy.workermanagement.model.Worker;
import java.util.List;

public interface WorkerService {
    List<Worker> getAllWorkers();
    WorkerDTO getWorkerById(Long id);
    void saveWorker(WorkerDTO dto);
    void deleteWorker(Long id);
    boolean isWorkerCodeDuplicate(String workerCode, Long id);
    boolean isPhoneDuplicate(String phone, Long id);
}
