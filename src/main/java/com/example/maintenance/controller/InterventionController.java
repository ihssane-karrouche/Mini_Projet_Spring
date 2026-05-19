package com.example.maintenance.controller;

import com.example.maintenance.entity.Intervention;
import com.example.maintenance.repository.EquipementRepository;
import com.example.maintenance.repository.InterventionRepository;
import com.example.maintenance.repository.TechnicienRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/interventions")
public class InterventionController {

    private final InterventionRepository interventionRepository;
    private final EquipementRepository equipementRepository;
    private final TechnicienRepository technicienRepository;

    public InterventionController(
            InterventionRepository interventionRepository,
            EquipementRepository equipementRepository,
            TechnicienRepository technicienRepository
    ) {
        this.interventionRepository = interventionRepository;
        this.equipementRepository = equipementRepository;
        this.technicienRepository = technicienRepository;
    }

    @GetMapping
    public String list(Model model) {

        model.addAttribute(
                "interventions",
                interventionRepository.findAll()
        );

        return "interventions/list";
    }

    @GetMapping("/new")
    public String form(Model model) {

        Intervention intervention = new Intervention();

        intervention.setDateOuverture(LocalDate.now());
        intervention.setStatut("OUVERTE");

        model.addAttribute("intervention", intervention);

        model.addAttribute(
                "equipements",
                equipementRepository.findAll()
        );

        model.addAttribute(
                "techniciens",
                technicienRepository.findAll()
        );

        return "interventions/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Intervention intervention) {

        interventionRepository.save(intervention);

        return "redirect:/interventions";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        Intervention intervention =
                interventionRepository.findById(id).orElseThrow();

        model.addAttribute("intervention", intervention);

        model.addAttribute(
                "equipements",
                equipementRepository.findAll()
        );

        model.addAttribute(
                "techniciens",
                technicienRepository.findAll()
        );

        return "interventions/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        interventionRepository.deleteById(id);

        return "redirect:/interventions";
    }

    @GetMapping("/close/{id}")
    public String close(@PathVariable Long id) {

        Intervention intervention =
                interventionRepository.findById(id).orElseThrow();

        intervention.setStatut("RESOLUE");

        intervention.setDateCloture(LocalDate.now());

        interventionRepository.save(intervention);

        return "redirect:/interventions";
    }
}