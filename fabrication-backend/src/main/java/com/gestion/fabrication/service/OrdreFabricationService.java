package com.gestion.fabrication.service;

import com.gestion.fabrication.model.OrdreFabrication;
import com.gestion.fabrication.repository.OrdreFabricationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdreFabricationService {

    private final OrdreFabricationRepository ordreRepository;

    public List<OrdreFabrication> getAll() {
        return ordreRepository.findAll();
    }

    public OrdreFabrication getById(Long id) {
        return ordreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ordre not found"));
    }

    public OrdreFabrication save(OrdreFabrication ordre) {
        return ordreRepository.save(ordre);
    }

    public OrdreFabrication update(Long id, OrdreFabrication updated) {
        OrdreFabrication ordre = getById(id);
        ordre.setProduit(updated.getProduit());
        ordre.setMachine(updated.getMachine());
        ordre.setQuantite(updated.getQuantite());
        ordre.setDate(updated.getDate());
        ordre.setEtat(updated.getEtat());
        return ordreRepository.save(ordre);
    }

    public void delete(Long id) {
        ordreRepository.deleteById(id);
    }

    public OrdreFabrication getActiveOrderByMachine(Long machineId) {
        return ordreRepository.findByMachineIdAndEtat(
                machineId, OrdreFabrication.EtatOrdre.EN_COURS);
    }
}