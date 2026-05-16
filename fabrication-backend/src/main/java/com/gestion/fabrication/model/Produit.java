package com.gestion.fabrication.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "produits")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String type;
    private Integer stock;
    private String fournisseur;
}