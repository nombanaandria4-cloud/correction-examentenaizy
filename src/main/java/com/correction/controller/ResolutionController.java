package com.correction.controller;

import com.correction.entity.Resolution;
import com.correction.repository.ResolutionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/resolutions")
public class ResolutionController {

    @Autowired
    private ResolutionRepository resolutionRepository;

    // READ - Liste toutes les résolutions
    @GetMapping
    public String listResolutions(Model model) {
        model.addAttribute("resolutions", resolutionRepository.findAll());
        model.addAttribute("title", "Gestion des Résolutions");
        return "resolutions/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("resolution", new Resolution());
        model.addAttribute("title", "Ajouter une Résolution");
        return "resolutions/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addResolution(@ModelAttribute Resolution resolution, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si le nom existe déjà
            if (resolutionRepository.existsByNom(resolution.getNom())) {
                redirectAttributes.addFlashAttribute("error", "Ce nom de résolution existe déjà !");
                return "redirect:/resolutions/add";
            }
            
            resolutionRepository.save(resolution);
            redirectAttributes.addFlashAttribute("success", "Résolution ajoutée avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Erreur : ce nom de résolution est déjà utilisé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout de la résolution : " + e.getMessage());
        }
        return "redirect:/resolutions";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Resolution resolution = resolutionRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Résolution non trouvée: " + id));
            model.addAttribute("resolution", resolution);
            model.addAttribute("title", "Modifier une Résolution");
            return "resolutions/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Résolution non trouvée !");
            return "redirect:/resolutions";
        }
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateResolution(@PathVariable Long id, @ModelAttribute Resolution resolution, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si la résolution existe
            if (!resolutionRepository.existsById(id)) {
                redirectAttributes.addFlashAttribute("error", "Résolution non trouvée !");
                return "redirect:/resolutions";
            }
            
            // Vérifier si le nom est utilisé par une autre résolution
            Resolution existingResolution = resolutionRepository.findByNom(resolution.getNom());
            if (existingResolution != null && !existingResolution.getId().equals(id)) {
                redirectAttributes.addFlashAttribute("error", "Ce nom de résolution est déjà utilisé par une autre résolution !");
                return "redirect:/resolutions/edit/" + id;
            }
            
            resolution.setId(id);
            resolutionRepository.save(resolution);
            redirectAttributes.addFlashAttribute("success", "Résolution mise à jour avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Erreur : ce nom de résolution est déjà utilisé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la mise à jour de la résolution : " + e.getMessage());
        }
        return "redirect:/resolutions";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteResolution(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si la résolution existe
            if (!resolutionRepository.existsById(id)) {
                redirectAttributes.addFlashAttribute("error", "Résolution non trouvée !");
                return "redirect:/resolutions";
            }
            
            resolutionRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Résolution supprimée avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Impossible de supprimer cette résolution car elle est utilisée dans des règles !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression de la résolution : " + e.getMessage());
        }
        return "redirect:/resolutions";
    }
}
