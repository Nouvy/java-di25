package com.test.di25;

import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=30)
    private String nom;
    private String adresse;
    private String codePostal;

    public void setNom(String nom) {
        this.nom = nom;
    }

    private String ville;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    private List<com.test.di25.Table> tables = new ArrayList<>();

    public List<com.test.di25.Table> getTables() {
        return tables;
    }

    public void setTables(List<com.test.di25.Table> tables) {
        this.tables = tables;
    }

    public void addTable(com.test.di25.Table table) {
        this.tables.add(table);
        table.setRestaurant(this);
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }
}
