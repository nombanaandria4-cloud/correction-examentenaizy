package com.correction.controller;

import com.correction.entity.Candidat;
import com.correction.repository.CandidatRepository;
import com.correction.repository.FeuilleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/candidats")
public class CandidatController {

    @Autowired
    private CandidatRepository candidatRepository;
    
    @Autowired
    private FeuilleRepository feuilleRepository;

    // READ - Liste tous les candidats
    @GetMapping
    public String listCandidats(Model model) {
        model.addAttribute("candidats", candidatRepository.findAll());
        model.addAttribute("title", "Gestion des Candidats");
        return "candidats/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("candidat", new Candidat());
        model.addAttribute("title", "Ajouter un Candidat");
        return "candidats/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addCandidat(@ModelAttribute Candidat candidat, RedirectAttributes redirectAttributes) {
        try {
            candidatRepository.save(candidat);
            redirectAttributes.addFlashAttribute("success", "Candidat ajouté avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout du candidat : " + e.getMessage());
        }
        return "redirect:/candidats";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Candidat candidat = candidatRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Candidat non trouvé: " + id));
            model.addAttribute("candidat", candidat);
            model.addAttribute("title", "Modifier un Candidat");
            return "candidats/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Candidat non trouvé !");
            return "redirect:/candidats";
        }
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateCandidat(@PathVariable Long id, @ModelAttribute Candidat candidat, RedirectAttributes redirectAttributes) {
        try {
            candidat.setId(id);
            candidatRepository.save(candidat);
            redirectAttributes.addFlashAttribute("success", "Candidat modifié avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification du candidat : " + e.getMessage());
        }
        return "redirect:/candidats";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteCandidat(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si le candidat est référencé dans des feuilles
            if (feuilleRepository.existsByCandidatId(id)) {
                redirectAttributes.addFlashAttribute("error", "Impossible de supprimer ce candidat car il est référencé dans des feuilles d'examen !");
                return "redirect:/candidats";
            }
            
            candidatRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Candidat supprimé avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Impossible de supprimer ce candidat car il est utilisé dans d'autres tables !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression du candidat : " + e.getMessage());
        }
        return "redirect:/candidats";
    }
}
