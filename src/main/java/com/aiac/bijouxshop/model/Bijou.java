package com.aiac.bijouxshop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name="bijoux")
public class Bijou {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;
    @NotBlank(message = "le nom est obligatoire")
    @Column(nullable = false)
    private String nom;
    @NotNull
    @Enumerated(EnumType.STRING)
    private CategorieBijou categorie;
    @NotBlank
    private String matiere;
    @DecimalMin(value = "0.0")
    @Column(nullable = false)
    private BigDecimal prix;
    @Min(0)
    private int stock;
    private String description;
    public Bijou() {}
    public enum CategorieBijou {
        BAGUE,COLIER,BRACELET,
        BOUCLE_OREILLE,PENDENTIF,MONTRE
    }

    public Bijou(String nom, CategorieBijou categorie,
                 String matiere, BigDecimal prix, int stock) {
        this.nom = nom;
        this.categorie = categorie;
        this.matiere = matiere;
        this.prix = prix;
        this.stock = stock;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public CategorieBijou getCategorie() { return categorie; }
    public void setCategorie(CategorieBijou c) { this.categorie = c; }
    public String getMatiere() { return matiere; }
    public void setMatiere(String matiere) { this.matiere = matiere; }
    public BigDecimal getPrix() { return prix; }
    public void setPrix(BigDecimal prix) { this.prix = prix; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
}




