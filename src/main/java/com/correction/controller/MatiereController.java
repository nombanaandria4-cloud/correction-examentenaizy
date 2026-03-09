package com.correction.controller;

import com.correction.entity.Matiere;
import com.correction.repository.MatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/matieres")
public class MatiereController {

    @Autowired
    private MatiereRepository matiereRepository;

    // READ - Liste toutes les matières
    @GetMapping
    public String listMatieres(Model model) {
        model.addAttribute("matieres", matiereRepository.findAll());
        model.addAttribute("title", "Gestion des Matières");
        return "matieres/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("matiere", new Matiere());
        model.addAttribute("title", "Ajouter une Matière");
        return "matieres/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addMatiere(@ModelAttribute Matiere matiere) {
        matiereRepository.save(matiere);
        return "redirect:/matieres";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Matiere matiere = matiereRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Matière non trouvée: " + id));
        model.addAttribute("matiere", matiere);
        model.addAttribute("title", "Modifier une Matière");
        return "matieres/form";
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateMatiere(@PathVariable Long id, @ModelAttribute Matiere matiere) {
        matiere.setId(id);
        matiereRepository.save(matiere);
        return "redirect:/matieres";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteMatiere(@PathVariable Long id) {
        matiereRepository.deleteById(id);
        return "redirect:/matieres";
    }
}
