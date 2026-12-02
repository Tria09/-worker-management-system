package com.roy.workermanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.roy.workermanagement.dto.WorkerDTO;
import com.roy.workermanagement.model.Designation;
import com.roy.workermanagement.model.Worker;
import com.roy.workermanagement.repository.DesignationRepository;
import com.roy.workermanagement.repository.WorkerRepository;
import com.roy.workermanagement.service.WorkerService;

@Service
public class WorkerServiceImpl implements WorkerService{
	
	private final WorkerRepository workerRepository;
    private final DesignationRepository designationRepository;

    public WorkerServiceImpl(WorkerRepository workerRepository, DesignationRepository designationRepository) {
        this.workerRepository = workerRepository;
        this.designationRepository = designationRepository;
    }

    @Override
    public List<Worker> getAllWorkers() {
        return workerRepository.findAll();
    }

    @Override
    public WorkerDTO getWorkerById(Long id) {
        Worker w = workerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid worker ID: " + id));

        WorkerDTO dto = new WorkerDTO();
        dto.setId(w.getId());
        dto.setWorkerCode(w.getWorkerCode());
        dto.setFullName(w.getFullName());
        dto.setPhone(w.getPhone());
        dto.setEmail(w.getEmail());
        dto.setSiteLocation(w.getSiteLocation());
        dto.setShift(w.getShift());
        dto.setJoiningDate(w.getJoiningDate());
        dto.setAddress(w.getAddress());
        dto.setActive(w.isActive());
        if (w.getDesignation() != null) {
            dto.setDesignationId(w.getDesignation().getId());
        }
        return dto;
    }

    @Override
    public void saveWorker(WorkerDTO dto) {
        Worker worker = (dto.getId() != null)
                ? workerRepository.findById(dto.getId()).orElse(new Worker())
                : new Worker();

        worker.setWorkerCode(dto.getWorkerCode());
        worker.setFullName(dto.getFullName());
        worker.setPhone(dto.getPhone());
        worker.setEmail(dto.getEmail());
        worker.setSiteLocation(dto.getSiteLocation());
        worker.setShift(dto.getShift());
        worker.setJoiningDate(dto.getJoiningDate());
        worker.setAddress(dto.getAddress());
        worker.setActive(dto.isActive());

        if (dto.getDesignationId() != null) {
            Designation designation = designationRepository.findById(dto.getDesignationId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid designation ID"));
            worker.setDesignation(designation);
        } else {
            worker.setDesignation(null);
        }

        workerRepository.save(worker);
    }

    @Override
    public void deleteWorker(Long id) {
        workerRepository.deleteById(id);
    }

    @Override
    public boolean isWorkerCodeDuplicate(String workerCode, Long id) {
        return workerRepository.findByWorkerCode(workerCode)
                .map(existing -> !existing.getId().equals(id))
                .orElse(false);
    }

    @Override
    public boolean isPhoneDuplicate(String phone, Long id) {
        return workerRepository.findByPhone(phone)
                .map(existing -> !existing.getId().equals(id))
                .orElse(false);
    }

}
