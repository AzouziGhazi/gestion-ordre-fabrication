package com.gestion.fabrication.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "machines")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Enumerated(EnumType.STRING)
    private EtatMachine etat;

    private LocalDate derniereMaintenance;

    public enum EtatMachine {
        EN_MARCHE, ARRETEE, MAINTENANCE
    }
}