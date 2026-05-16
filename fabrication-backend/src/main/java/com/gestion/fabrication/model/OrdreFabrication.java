package com.gestion.fabrication.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "ordres_fabrication")
public class OrdreFabrication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    private Integer quantite;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private EtatOrdre etat;

    public enum EtatOrdre {
        EN_ATTENTE, EN_COURS, TERMINE, PARTIEL
    }
}
