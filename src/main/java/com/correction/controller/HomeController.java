package com.correction.controller;

import com.correction.entity.Feuille;
import com.correction.repository.FeuilleRepository;
import com.correction.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private FeuilleRepository feuilleRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/home")
    public String homeAlt() {
        return "index";
    }

    // Afficher le formulaire de calcul
    @GetMapping("/notes/calcul")
    public String showCalculForm(Model model) {
        model.addAttribute("title", "Calcul de Note Finale");
        return "calcul-note";
    }

    // Traiter le calcul de note
    @PostMapping("/notes/calcul")
    public String calculerNote(@RequestParam Long idEleve, @RequestParam Long idMatiere, Model model) {
        try {
            // Trouver la feuille correspondante
            Feuille feuille = feuilleRepository.findByCandidatIdAndMatiereId(idEleve, idMatiere);
            
            if (feuille == null) {
                model.addAttribute("error", "Aucune feuille d'examen trouvée pour cet élève et cette matière");
                model.addAttribute("title", "Calcul de Note Finale");
                return "calcul-note";
            }

            // Calculer la note finale
            Double noteFinale = noteService.calculerNoteFinale(feuille.getId());

            // Ajouter les résultats au modèle
            model.addAttribute("noteFinale", noteFinale);
            model.addAttribute("idEleve", idEleve);
            model.addAttribute("idMatiere", idMatiere);
            model.addAttribute("success", true);
            model.addAttribute("title", "Résultat du Calcul");

        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors du calcul: " + e.getMessage());
            model.addAttribute("title", "Calcul de Note Finale");
        }

        return "calcul-note";
    }
}
