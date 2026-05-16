package com.gestion.fabrication.service;

import com.gestion.fabrication.model.Machine;
import com.gestion.fabrication.repository.MachineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MachineService {

    private final MachineRepository machineRepository;

    public List<Machine> getAll() {
        return machineRepository.findAll();
    }

    public Machine getById(Long id) {
        return machineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Machine not found"));
    }

    public Machine save(Machine machine) {
        return machineRepository.save(machine);
    }

    public Machine update(Long id, Machine updated) {
        Machine machine = getById(id);
        machine.setNom(updated.getNom());
        machine.setEtat(updated.getEtat());
        machine.setDerniereMaintenance(updated.getDerniereMaintenance());
        return machineRepository.save(machine);
    }

    public void delete(Long id) {
        machineRepository.deleteById(id);
    }
}