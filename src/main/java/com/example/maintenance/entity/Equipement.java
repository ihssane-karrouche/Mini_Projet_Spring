package com.example.maintenance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String code;

    private String type;

    private String criticite;

    private String site;

    public Equipement() {
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getType() {
        return type;
    }

    public String getCriticite() {
        return criticite;
    }

    public String getSite() {
        return site;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setCriticite(String criticite) {
        this.criticite = criticite;
    }

    public void setSite(String site) {
        this.site = site;
    }
}