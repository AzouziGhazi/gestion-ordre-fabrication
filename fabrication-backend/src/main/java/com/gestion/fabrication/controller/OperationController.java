package com.gestion.fabrication.controller;

import com.gestion.fabrication.model.Operation;
import com.gestion.fabrication.service.OperationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/operations")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OperationController {

    private final OperationService operationService;

    @GetMapping
    public List<Operation> getAll() {
        return operationService.getAll();
    }

    @GetMapping("/active")
    public List<Operation> getActive() {
        return operationService.getActiveOperations();
    }

    @GetMapping("/machine/{machineId}")
    public List<Operation> getByMachine(@PathVariable Long machineId) {
        return operationService.getByMachine(machineId);
    }

    @PostMapping("/start")
    public ResponseEntity<Operation> start(@RequestBody Operation operation) {
        return ResponseEntity.ok(operationService.startOperation(operation));
    }

    @PutMapping("/stop/{id}")
    public ResponseEntity<Operation> stop(@PathVariable Long id, @RequestParam Integer quantite) {
        return ResponseEntity.ok(operationService.stopOperation(id, quantite));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        operationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
