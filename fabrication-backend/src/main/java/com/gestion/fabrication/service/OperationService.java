package com.gestion.fabrication.service;

import com.gestion.fabrication.model.Machine;
import com.gestion.fabrication.model.Operation;
import com.gestion.fabrication.model.OrdreFabrication;
import com.gestion.fabrication.repository.MachineRepository;
import com.gestion.fabrication.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OperationService {

    private final OperationRepository operationRepository;
    private final MachineRepository machineRepository;

    public List<Operation> getAll() {
        return operationRepository.findAll();
    }

    public List<Operation> getActiveOperations() {
        return operationRepository.findByFinIsNull();
    }

    public List<Operation> getByMachine(Long machineId) {
        return operationRepository.findByMachineId(machineId);
    }

    public Operation startOperation(Operation operation) {
        operation.setDebut(LocalDateTime.now());
        operation.setFin(null);

        // Update machine state
        Machine machine = operation.getMachine();
        machine.setEtat(operation.getEtatMachine());
        machineRepository.save(machine);

        return operationRepository.save(operation);
    }

    public Operation stopOperation(Long id, Integer quantiteProduite) {
        Operation operation = operationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operation not found"));

        operation.setFin(LocalDateTime.now());
        operation.setQuantiteProduite(quantiteProduite);

        // Set machine back to ARRETEE
        Machine machine = operation.getMachine();
        machine.setEtat(Machine.EtatMachine.ARRETEE);
        machineRepository.save(machine);

        return operationRepository.save(operation);
    }

    public void delete(Long id) {
        operationRepository.deleteById(id);
    }
}