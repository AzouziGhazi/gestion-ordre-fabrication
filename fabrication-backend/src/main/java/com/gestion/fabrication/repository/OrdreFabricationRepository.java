package com.gestion.fabrication.repository;

import com.gestion.fabrication.model.OrdreFabrication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdreFabricationRepository extends JpaRepository<OrdreFabrication, Long> {
        OrdreFabrication findByMachineIdAndEtat(Long machineId, OrdreFabrication.EtatOrdre etat);
}