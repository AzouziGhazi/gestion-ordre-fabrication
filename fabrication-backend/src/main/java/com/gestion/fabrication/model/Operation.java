package com.gestion.fabrication.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "operations")
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ordre_id")
    private OrdreFabrication ordre;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    private Integer quantiteProduite;
    private LocalDateTime debut;
    private LocalDateTime fin;

    @Enumerated(EnumType.STRING)
    private Machine.EtatMachine etatMachine;
}