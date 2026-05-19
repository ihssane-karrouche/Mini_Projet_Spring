package com.example.maintenance.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Intervention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateOuverture;

    private LocalDate dateCloture;

    private String priorite;

    private String statut;

    @ManyToOne
    private Equipement equipement;

    @ManyToOne
    private Technicien technicien;

    public Intervention() {
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDateOuverture() {
        return dateOuverture;
    }

    public LocalDate getDateCloture() {
        return dateCloture;
    }

    public String getPriorite() {
        return priorite;
    }

    public String getStatut() {
        return statut;
    }

    public Equipement getEquipement() {
        return equipement;
    }

    public Technicien getTechnicien() {
        return technicien;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateOuverture(LocalDate dateOuverture) {
        this.dateOuverture = dateOuverture;
    }

    public void setDateCloture(LocalDate dateCloture) {
        this.dateCloture = dateCloture;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setEquipement(Equipement equipement) {
        this.equipement = equipement;
    }

    public void setTechnicien(Technicien technicien) {
        this.technicien = technicien;
    }
}