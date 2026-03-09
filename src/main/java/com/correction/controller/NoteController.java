package com.correction.controller;

import com.correction.entity.Note;
import com.correction.entity.Feuille;
import com.correction.entity.Correcteur;
import com.correction.repository.NoteRepository;
import com.correction.repository.FeuilleRepository;
import com.correction.repository.CorrecteurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private FeuilleRepository feuilleRepository;

    @Autowired
    private CorrecteurRepository correcteurRepository;

    // READ - Liste toutes les notes
    @GetMapping
    public String listNotes(Model model) {
        model.addAttribute("notes", noteRepository.findAll());
        model.addAttribute("title", "Gestion des Notes");
        return "notes/list";
    }

    // CREATE - Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("note", new Note());
        model.addAttribute("feuilles", feuilleRepository.findAll());
        model.addAttribute("correcteurs", correcteurRepository.findAll());
        model.addAttribute("title", "Ajouter une Note");
        return "notes/form";
    }

    // CREATE - Traitement du formulaire
    @PostMapping("/add")
    public String addNote(@ModelAttribute Note note, @RequestParam Long feuilleId, @RequestParam Long correcteurId) {
        Feuille feuille = feuilleRepository.findById(feuilleId)
                .orElseThrow(() -> new IllegalArgumentException("Feuille non trouvée: " + feuilleId));
        Correcteur correcteur = correcteurRepository.findById(correcteurId)
                .orElseThrow(() -> new IllegalArgumentException("Correcteur non trouvé: " + correcteurId));
        
        note.setFeuille(feuille);
        note.setCorrecteur(correcteur);
        noteRepository.save(note);
        return "redirect:/notes";
    }

    // UPDATE - Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Note non trouvée: " + id));
        model.addAttribute("note", note);
        model.addAttribute("feuilles", feuilleRepository.findAll());
        model.addAttribute("correcteurs", correcteurRepository.findAll());
        model.addAttribute("title", "Modifier une Note");
        return "notes/form";
    }

    // UPDATE - Traitement du formulaire
    @PostMapping("/edit/{id}")
    public String updateNote(@PathVariable Long id, @ModelAttribute Note note, @RequestParam Long feuilleId, @RequestParam Long correcteurId) {
        note.setId(id);
        Feuille feuille = feuilleRepository.findById(feuilleId)
                .orElseThrow(() -> new IllegalArgumentException("Feuille non trouvée: " + feuilleId));
        Correcteur correcteur = correcteurRepository.findById(correcteurId)
                .orElseThrow(() -> new IllegalArgumentException("Correcteur non trouvé: " + correcteurId));
        
        note.setFeuille(feuille);
        note.setCorrecteur(correcteur);
        noteRepository.save(note);
        return "redirect:/notes";
    }

    // DELETE - Suppression
    @GetMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteRepository.deleteById(id);
        return "redirect:/notes";
    }
}
