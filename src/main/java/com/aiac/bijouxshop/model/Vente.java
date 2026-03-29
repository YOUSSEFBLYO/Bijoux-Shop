package com.aiac.bijouxshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ventes")
public class Vente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Column(nullable = false)
    private LocalDateTime dateVente;

    @OneToMany(mappedBy = "vente", cascade = CascadeType.ALL)
    private List<LigneVente> lignes;

    private BigDecimal montantTotal;

    @Enumerated(EnumType.STRING)
    private StatutVente statut;

    public enum StatutVente {
        EN_COURS, VALIDEE, EXPEDIEE, LIVREE, ANNULEE
    }

    // Constructeurs
    public Vente() {
        this.dateVente = LocalDateTime.now();
        this.statut = StatutVente.EN_COURS;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Client getClient() { return client; }
    public void setClient(Client c) { this.client = c; }
    public LocalDateTime getDateVente() { return dateVente; }
    public void setDateVente(LocalDateTime d) { this.dateVente = d; }
    public List<LigneVente> getLignes() { return lignes; }
    public void setLignes(List<LigneVente> l) { this.lignes = l; }
    public BigDecimal getMontantTotal() { return montantTotal; }
    public void setMontantTotal(BigDecimal m) { this.montantTotal = m; }
    public StatutVente getStatut() { return statut; }
    public void setStatut(StatutVente s) { this.statut = s; }
}
