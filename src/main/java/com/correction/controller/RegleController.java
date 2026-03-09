package com.correction.controller;

import com.correction.entity.RegleParametre;
import com.correction.entity.Matiere;
import com.correction.entity.Operateur;
import com.correction.entity.Resolution;
import com.correction.repository.RegleParametreRepository;
import com.correction.repository.MatiereRepository;
import com.correction.repository.OperateurRepository;
import com.correction.repository.ResolutionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/regles")
public class RegleController {

    @Autowired
    private RegleParametreRepository regleParametreRepository;

    @Autowired
    private MatiereRepository matiereRepository;

    @Autowired
    private OperateurRepository operateurRepository;

    @Autowired
    private ResolutionRepository resolutionRepository;

    // READ - Liste toutes les règles
    @GetMapping
    public String listRegles(Model model) {
        model.addAttribute("regles", regleParametreRepository.findAllWithDetails());
        model.addAttribute("title", "Gestion des Règles de Calcul");
        return "regles/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("regle", new RegleParametre());
        model.addAttribute("matieres", matiereRepository.findAll());
        model.addAttribute("operateurs", operateurRepository.findAll());
        model.addAttribute("resolutions", resolutionRepository.findAll());
        model.addAttribute("title", "Ajouter une Règle");
        return "regles/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addRegle(@ModelAttribute RegleParametre regle, @RequestParam Long matiereId, 
                          @RequestParam Long operateurId, @RequestParam Long resolutionId, RedirectAttributes redirectAttributes) {
        try {
            Matiere matiere = matiereRepository.findById(matiereId)
                    .orElseThrow(() -> new IllegalArgumentException("Matière non trouvée: " + matiereId));
            Operateur operateur = operateurRepository.findById(operateurId)
                    .orElseThrow(() -> new IllegalArgumentException("Opérateur non trouvé: " + operateurId));
            Resolution resolution = resolutionRepository.findById(resolutionId)
                    .orElseThrow(() -> new IllegalArgumentException("Résolution non trouvée: " + resolutionId));
            
            regle.setMatiere(matiere);
            regle.setOperateur(operateur);
            regle.setResolution(resolution);
            regleParametreRepository.save(regle);
            redirectAttributes.addFlashAttribute("success", "Règle ajoutée avec succès !");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/regles/add";
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Erreur : une règle existe déjà pour cette matière avec ces paramètres !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout de la règle : " + e.getMessage());
        }
        return "redirect:/regles";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            RegleParametre regle = regleParametreRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Règle non trouvée: " + id));
            model.addAttribute("regle", regle);
            model.addAttribute("matieres", matiereRepository.findAll());
            model.addAttribute("operateurs", operateurRepository.findAll());
            model.addAttribute("resolutions", resolutionRepository.findAll());
            model.addAttribute("title", "Modifier une Règle");
            return "regles/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Règle non trouvée !");
            return "redirect:/regles";
        }
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateRegle(@PathVariable Long id, @ModelAttribute RegleParametre regle, 
                             @RequestParam Long matiereId, @RequestParam Long operateurId, @RequestParam Long resolutionId, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si la règle existe
            if (!regleParametreRepository.existsById(id)) {
                redirectAttributes.addFlashAttribute("error", "Règle non trouvée !");
                return "redirect:/regles";
            }
            
            regle.setId(id);
            Matiere matiere = matiereRepository.findById(matiereId)
                    .orElseThrow(() -> new IllegalArgumentException("Matière non trouvée: " + matiereId));
            Operateur operateur = operateurRepository.findById(operateurId)
                    .orElseThrow(() -> new IllegalArgumentException("Opérateur non trouvé: " + operateurId));
            Resolution resolution = resolutionRepository.findById(resolutionId)
                    .orElseThrow(() -> new IllegalArgumentException("Résolution non trouvée: " + resolutionId));
            
            regle.setMatiere(matiere);
            regle.setOperateur(operateur);
            regle.setResolution(resolution);
            regleParametreRepository.save(regle);
            redirectAttributes.addFlashAttribute("success", "Règle mise à jour avec succès !");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/regles/edit/" + id;
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Erreur : une règle existe déjà pour cette matière avec ces paramètres !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la mise à jour de la règle : " + e.getMessage());
        }
        return "redirect:/regles";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteRegle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            // Vérifier si la règle existe
            if (!regleParametreRepository.existsById(id)) {
                redirectAttributes.addFlashAttribute("error", "Règle non trouvée !");
                return "redirect:/regles";
            }
            
            regleParametreRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Règle supprimée avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Impossible de supprimer cette règle car elle est référencée par d'autres entités !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression de la règle : " + e.getMessage());
        }
        return "redirect:/regles";
    }
}
