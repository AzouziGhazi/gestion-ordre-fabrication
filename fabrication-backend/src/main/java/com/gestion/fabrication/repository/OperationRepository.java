package com.gestion.fabrication.repository;

import com.gestion.fabrication.model.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OperationRepository extends JpaRepository<Operation, Long> {

    List<Operation> findByFinIsNull();

    List<Operation> findByMachineId(Long machineId);
}