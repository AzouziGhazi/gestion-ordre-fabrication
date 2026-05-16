package com.gestion.fabrication.controller;

import com.gestion.fabrication.model.OrdreFabrication;
import com.gestion.fabrication.service.OrdreFabricationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ordres")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrdreFabricationController {

    private final OrdreFabricationService ordreService;

    @GetMapping
    public List<OrdreFabrication> getAll() {
        return ordreService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdreFabrication> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ordreService.getById(id));
    }

    @GetMapping("/machine/{machineId}/active")
    public ResponseEntity<OrdreFabrication> getActiveByMachine(@PathVariable Long machineId) {
        return ResponseEntity.ok(ordreService.getActiveOrderByMachine(machineId));
    }

    @PostMapping
    public ResponseEntity<OrdreFabrication> create(@RequestBody OrdreFabrication ordre) {
        return ResponseEntity.ok(ordreService.save(ordre));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdreFabrication> update(@PathVariable Long id, @RequestBody OrdreFabrication ordre) {
        return ResponseEntity.ok(ordreService.update(id, ordre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ordreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}