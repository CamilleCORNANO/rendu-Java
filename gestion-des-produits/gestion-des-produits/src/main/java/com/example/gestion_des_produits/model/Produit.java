package com.example.gestion_des_produits.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String nom;
    private String typeThe;
    private String origine;
    private float prix;
    private int quantiteStock;
    private String description;
    private LocalDate dateReception;


    public static Object findAll() {
    }
}


