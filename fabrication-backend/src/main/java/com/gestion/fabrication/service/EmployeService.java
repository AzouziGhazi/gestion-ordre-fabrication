package com.gestion.fabrication.service;

import com.gestion.fabrication.model.Employe;
import com.gestion.fabrication.repository.EmployeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<Employe> getAll() {
        return employeRepository.findAll();
    }

    public Employe getById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe not found"));
    }

    public Employe save(Employe employe) {
        return employeRepository.save(employe);
    }

    public Employe update(Long id, Employe updated) {
        Employe employe = getById(id);
        employe.setNom(updated.getNom());
        employe.setPoste(updated.getPoste());
        employe.setMachineAssignee(updated.getMachineAssignee());
        return employeRepository.save(employe);
    }

    public void delete(Long id) {
        employeRepository.deleteById(id);
    }
}