package com.correction.controller;

import com.correction.entity.Operateur;
import com.correction.repository.OperateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/operateurs")
public class OperateurController {

    @Autowired
    private OperateurRepository operateurRepository;

    // READ - Liste tous les opérateurs
    @GetMapping
    public String listOperateurs(Model model) {
        model.addAttribute("operateurs", operateurRepository.findAll());
        model.addAttribute("title", "Gestion des Opérateurs");
        return "operateurs/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("operateur", new Operateur());
        model.addAttribute("title", "Ajouter un Opérateur");
        return "operateurs/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addOperateur(@ModelAttribute Operateur operateur, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si le code existe déjà
            if (operateurRepository.existsByCode(operateur.getCode())) {
                redirectAttributes.addFlashAttribute("error", "Ce code d'opérateur existe déjà !");
                return "redirect:/operateurs/add";
            }
            
            operateurRepository.save(operateur);
            redirectAttributes.addFlashAttribute("success", "Opérateur ajouté avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Erreur : ce code d'opérateur est déjà utilisé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout de l'opérateur : " + e.getMessage());
        }
        return "redirect:/operateurs";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Operateur operateur = operateurRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Opérateur non trouvé: " + id));
            model.addAttribute("operateur", operateur);
            model.addAttribute("title", "Modifier un Opérateur");
            return "operateurs/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Opérateur non trouvé !");
            return "redirect:/operateurs";
        }
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateOperateur(@PathVariable Long id, @ModelAttribute Operateur operateur, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si l'opérateur existe
            if (!operateurRepository.existsById(id)) {
                redirectAttributes.addFlashAttribute("error", "Opérateur non trouvé !");
                return "redirect:/operateurs";
            }
            
            // Vérifier si le code est utilisé par un autre opérateur
            Operateur existingOperateur = operateurRepository.findByCode(operateur.getCode());
            if (existingOperateur != null && !existingOperateur.getId().equals(id)) {
                redirectAttributes.addFlashAttribute("error", "Ce code d'opérateur est déjà utilisé par un autre opérateur !");
                return "redirect:/operateurs/edit/" + id;
            }
            
            operateur.setId(id);
            operateurRepository.save(operateur);
            redirectAttributes.addFlashAttribute("success", "Opérateur mis à jour avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Erreur : ce code d'opérateur est déjà utilisé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la mise à jour de l'opérateur : " + e.getMessage());
        }
        return "redirect:/operateurs";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteOperateur(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si l'opérateur existe
            if (!operateurRepository.existsById(id)) {
                redirectAttributes.addFlashAttribute("error", "Opérateur non trouvé !");
                return "redirect:/operateurs";
            }
            
            operateurRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Opérateur supprimé avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Impossible de supprimer cet opérateur car il est utilisé dans des règles !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression de l'opérateur : " + e.getMessage());
        }
        return "redirect:/operateurs";
    }
}
