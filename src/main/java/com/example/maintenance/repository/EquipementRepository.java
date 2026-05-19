package com.example.maintenance.repository;

import com.example.maintenance.entity.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipementRepository extends JpaRepository<Equipement, Long> {

    List<Equipement> findBySite(String site);
}