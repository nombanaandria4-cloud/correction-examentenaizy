package com.correction.controller;

import com.correction.entity.Feuille;
import com.correction.entity.Candidat;
import com.correction.entity.Matiere;
import com.correction.repository.FeuilleRepository;
import com.correction.repository.CandidatRepository;
import com.correction.repository.MatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/feuilles")
public class FeuilleController {

    @Autowired
    private FeuilleRepository feuilleRepository;

    @Autowired
    private CandidatRepository candidatRepository;

    @Autowired
    private MatiereRepository matiereRepository;

    // READ - Liste toutes les feuilles
    @GetMapping
    public String listFeuilles(Model model) {
        model.addAttribute("feuilles", feuilleRepository.findAll());
        model.addAttribute("title", "Gestion des Feuilles");
        return "feuilles/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("feuille", new Feuille());
        model.addAttribute("candidats", candidatRepository.findAll());
        model.addAttribute("matieres", matiereRepository.findAll());
        model.addAttribute("title", "Ajouter une Feuille");
        return "feuilles/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addFeuille(@ModelAttribute Feuille feuille, @RequestParam Long candidatId, @RequestParam Long matiereId, RedirectAttributes redirectAttributes) {
        try {
            Candidat candidat = candidatRepository.findById(candidatId)
                    .orElseThrow(() -> new IllegalArgumentException("Candidat non trouvé: " + candidatId));
            Matiere matiere = matiereRepository.findById(matiereId)
                    .orElseThrow(() -> new IllegalArgumentException("Matière non trouvée: " + matiereId));
            
            feuille.setCandidat(candidat);
            feuille.setMatiere(matiere);
            feuilleRepository.save(feuille);
            redirectAttributes.addFlashAttribute("success", "Feuille ajoutée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout de la feuille : " + e.getMessage());
        }
        return "redirect:/feuilles";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Feuille feuille = feuilleRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Feuille non trouvée: " + id));
            model.addAttribute("feuille", feuille);
            model.addAttribute("candidats", candidatRepository.findAll());
            model.addAttribute("matieres", matiereRepository.findAll());
            model.addAttribute("title", "Modifier une Feuille");
            return "feuilles/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Feuille non trouvée !");
            return "redirect:/feuilles";
        }
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateFeuille(@PathVariable Long id, @ModelAttribute Feuille feuille, @RequestParam Long candidatId, @RequestParam Long matiereId, RedirectAttributes redirectAttributes) {
        try {
            feuille.setId(id);
            Candidat candidat = candidatRepository.findById(candidatId)
                    .orElseThrow(() -> new IllegalArgumentException("Candidat non trouvé: " + candidatId));
            Matiere matiere = matiereRepository.findById(matiereId)
                    .orElseThrow(() -> new IllegalArgumentException("Matière non trouvée: " + matiereId));
            
            feuille.setCandidat(candidat);
            feuille.setMatiere(matiere);
            feuilleRepository.save(feuille);
            redirectAttributes.addFlashAttribute("success", "Feuille modifiée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification de la feuille : " + e.getMessage());
        }
        return "redirect:/feuilles";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteFeuille(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            feuilleRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Feuille supprimée avec succès !");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Impossible de supprimer cette feuille car elle est utilisée dans d'autres tables !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression de la feuille : " + e.getMessage());
        }
        return "redirect:/feuilles";
    }
}
