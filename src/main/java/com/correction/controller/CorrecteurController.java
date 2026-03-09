package com.correction.controller;

import com.correction.entity.Correcteur;
import com.correction.repository.CorrecteurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/correcteurs")
public class CorrecteurController {

    @Autowired
    private CorrecteurRepository correcteurRepository;

    // READ - Liste tous les correcteurs
    @GetMapping
    public String listCorrecteurs(Model model) {
        model.addAttribute("correcteurs", correcteurRepository.findAll());
        model.addAttribute("title", "Gestion des Correcteurs");
        return "correcteurs/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("correcteur", new Correcteur());
        model.addAttribute("title", "Ajouter un Correcteur");
        return "correcteurs/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addCorrecteur(@ModelAttribute Correcteur correcteur, RedirectAttributes redirectAttributes) {
        try {
            correcteurRepository.save(correcteur);
            redirectAttributes.addFlashAttribute("success", "Correcteur ajouté avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Cet email est déjà utilisé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout du correcteur : " + e.getMessage());
        }
        return "redirect:/correcteurs";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Correcteur correcteur = correcteurRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Correcteur non trouvé: " + id));
            model.addAttribute("correcteur", correcteur);
            model.addAttribute("title", "Modifier un Correcteur");
            return "correcteurs/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Correcteur non trouvé !");
            return "redirect:/correcteurs";
        }
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateCorrecteur(@PathVariable Long id, @ModelAttribute Correcteur correcteur, RedirectAttributes redirectAttributes) {
        try {
            correcteur.setId(id);
            correcteurRepository.save(correcteur);
            redirectAttributes.addFlashAttribute("success", "Correcteur modifié avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Cet email est déjà utilisé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification du correcteur : " + e.getMessage());
        }
        return "redirect:/correcteurs";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteCorrecteur(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            correcteurRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Correcteur supprimé avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Impossible de supprimer ce correcteur car il est utilisé dans d'autres tables !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression du correcteur : " + e.getMessage());
        }
        return "redirect:/correcteurs";
    }
}
