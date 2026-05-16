package com.gestion.fabrication.service;

import com.gestion.fabrication.model.Produit;
import com.gestion.fabrication.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<Produit> getAll() {
        return produitRepository.findAll();
    }

    public Produit getById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
    }

    public Produit save(Produit produit) {
        return produitRepository.save(produit);
    }

    public Produit update(Long id, Produit updated) {
        Produit produit = getById(id);
        produit.setNom(updated.getNom());
        produit.setType(updated.getType());
        produit.setStock(updated.getStock());
        produit.setFournisseur(updated.getFournisseur());
        return produitRepository.save(produit);
    }

    public void delete(Long id) {
        produitRepository.deleteById(id);
    }
}