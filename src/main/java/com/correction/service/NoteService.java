package com.correction.service;

import com.correction.entity.*;
import com.correction.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;
    
    @Autowired
    private FeuilleRepository feuilleRepository;
    
    @Autowired
    private RegleParametreRepository regleParametreRepository;

    /**
     * Calcule la note finale selon les règles de la matière
     */
    public Double calculerNoteFinale(Long feuilleId) {
        // Récupérer les notes de la feuille
        List<Note> notes = noteRepository.findByFeuilleId(feuilleId);
        
        if (notes.isEmpty()) {
            throw new IllegalStateException("Aucune note trouvée pour la feuille: " + feuilleId);
        }

        // Extraire les valeurs des notes
        List<Double> valeursNotes = new ArrayList<>();
        for (Note note : notes) {
            valeursNotes.add(note.getValeurNoteAsDouble());
        }

        // DEBUG: Afficher les notes
        System.out.println("🔍 Notes trouvées pour feuille " + feuilleId + ": " + valeursNotes);

        // Cas 1: toutes les notes sont identiques
        if (toutesNotesIdentiques(valeursNotes)) {
            System.out.println("✅ Toutes les notes sont identiques: " + valeursNotes.get(0));
            return valeursNotes.get(0);
        }

        // Récupérer la matière de la feuille
        Optional<Feuille> feuilleOpt = feuilleRepository.findById(feuilleId);
        if (!feuilleOpt.isPresent()) {
            throw new IllegalArgumentException("Feuille non trouvée: " + feuilleId);
        }

        Long matiereId = feuilleOpt.get().getMatiere().getId();
        System.out.println("📚 Matière ID: " + matiereId);
        
        // Récupérer les règles de la matière
        List<RegleParametre> regles = regleParametreRepository.findByMatiereIdWithDetails(matiereId);
        
        if (regles.isEmpty()) {
            System.out.println("⚠️ Aucune règle trouvée, utilisation de la moyenne par défaut");
            return calculerMoyenne(valeursNotes);
        }

        // Appliquer la première règle trouvée
        RegleParametre regle = regles.get(0);
        String operateurCode = regle.getOperateur().getCode();
        String resolutionNom = regle.getResolution().getNom();
        Double seuil = regle.getSeuil();
        
        System.out.println("🎯 Règle appliquée: " + operateurCode + " (seuil: " + seuil + ") → " + resolutionNom);
        
        switch (operateurCode) {
            case "MOYENNE": return calculerMoyenne(valeursNotes);
            case "MAX": return Collections.max(valeursNotes);
            case "MIN": return Collections.min(valeursNotes);
            case "ECART": return calculerAvecEcart(valeursNotes, regle);
            case "SUP_EGAL": return calculerAvecSupEgal(valeursNotes, regle);
            case "INF_EGAL": return calculerAvecInfEgal(valeursNotes, regle);
            default: 
                System.out.println("❌ Opérateur inconnu, utilisation de la moyenne");
                return calculerMoyenne(valeursNotes);
        }
    }

    /**
     * Vérifie si toutes les notes sont identiques
     */
    private boolean toutesNotesIdentiques(List<Double> notes) {
        if (notes.size() <= 1) {
            return true;
        }
        Double premiereNote = notes.get(0);
        for (Double note : notes) {
            if (!note.equals(premiereNote)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calcule la moyenne des notes
     */
    private Double calculerMoyenne(List<Double> notes) {
        double somme = 0;
        for (Double note : notes) {
            somme += note;
        }
        return somme / notes.size();
    }

    /**
     * Calcule avec la méthode des écarts
     */
    private Double calculerAvecEcart(List<Double> notes, RegleParametre regle) {
        double ecartTotal = 0;
        for (int i = 0; i < notes.size(); i++) {
            for (int j = i + 1; j < notes.size(); j++) {
                ecartTotal += Math.abs(notes.get(i) - notes.get(j));
            }
        }
        System.out.println("📐 Écart total calculé: " + ecartTotal);
        Double seuil = regle.getSeuil();
        if (seuil == null) {
            System.out.println("⚡ Pas de seuil, application directe de la résolution");
            return appliquerResolution(notes, regle.getResolution());
        }
        if (ecartTotal > seuil) {
            System.out.println("✅ Écart (" + ecartTotal + ") > seuil (" + seuil + "), application de la résolution");
            return appliquerResolution(notes, regle.getResolution());
        } else {
            System.out.println("❌ Écart (" + ecartTotal + ") ≤ seuil (" + seuil + "), calcul de la moyenne");
            return calculerMoyenne(notes);
        }
    }

    private Double calculerAvecSupEgal(List<Double> notes, RegleParametre regle) {
        System.out.println("🔍 Calcul avec opérateur SUP_EGAL");
        Double seuil = regle.getSeuil();
        if (seuil == null) {
            System.out.println("⚡ Pas de seuil, application directe de la résolution");
            return appliquerResolution(notes, regle.getResolution());
        }
        
        boolean toutesSuperieuresEgales = notes.stream().allMatch(note -> note >= seuil);
        System.out.println("🔍 Toutes les notes ≥ " + seuil + " ? " + toutesSuperieuresEgales);
        
        if (toutesSuperieuresEgales) {
            System.out.println("✅ Toutes les notes sont supérieures ou égales au seuil, application de la résolution");
            return appliquerResolution(notes, regle.getResolution());
        } else {
            System.out.println("❌ Au moins une note est inférieure au seuil, calcul de la moyenne");
            return calculerMoyenne(notes);
        }
    }

    private Double calculerAvecInfEgal(List<Double> notes, RegleParametre regle) {
        System.out.println("🔍 Calcul avec opérateur INF_EGAL");
        Double seuil = regle.getSeuil();
        if (seuil == null) {
            System.out.println("⚡ Pas de seuil, application directe de la résolution");
            return appliquerResolution(notes, regle.getResolution());
        }
        
        boolean toutesInferieuresEgales = notes.stream().allMatch(note -> note <= seuil);
        System.out.println("🔍 Toutes les notes ≤ " + seuil + " ? " + toutesInferieuresEgales);
        
        if (toutesInferieuresEgales) {
            System.out.println("✅ Toutes les notes sont inférieures ou égales au seuil, application de la résolution");
            return appliquerResolution(notes, regle.getResolution());
        } else {
            System.out.println("❌ Au moins une note est supérieure au seuil, calcul de la moyenne");
            return calculerMoyenne(notes);
        }
    }

    /**
     * Applique une résolution selon les règles
     */
    private Double appliquerResolution(List<Double> notes, Resolution resolution) {
        String nomResolution = resolution.getNom();
        
        System.out.println("🎯 Application de la résolution: " + nomResolution);
        System.out.println("📝 Notes disponibles: " + notes);
        
        switch (nomResolution) {
            case "PREMIER":
                Double premier = notes.get(0);
                System.out.println("🥇 PREMIER note: " + premier);
                return premier;
            case "DEUXIEME":
                Double deuxieme = notes.size() >= 2 ? notes.get(1) : notes.get(0);
                System.out.println("🥈 DEUXIEME note: " + deuxieme);
                return deuxieme;
            case "TROISIEME":
                Double troisieme = notes.size() >= 3 ? notes.get(2) : notes.get(notes.size() - 1);
                System.out.println("🥉 TROISIEME note: " + troisieme);
                return troisieme;
            case "MOYENNE":
                Double moyenne = calculerMoyenne(notes);
                System.out.println("📊 MOYENNE: " + moyenne);
                return moyenne;
            default:
                System.out.println("❌ Résolution inconnue: " + nomResolution + ", utilisation de la moyenne");
                return calculerMoyenne(notes);
        }
    }

    /**
     * Vérifie si une feuille peut être notée
     */
    @Transactional(readOnly = true)
    public boolean peutCalculerNoteFinale(Long feuilleId) {
        Long nombreNotes = noteRepository.countByFeuilleId(feuilleId);
        return nombreNotes >= 1;
    }

    /**
     * Récupère toutes les notes d'une feuille
     */
    @Transactional(readOnly = true)
    public List<Note> getNotesByFeuille(Long feuilleId) {
        return noteRepository.findByFeuilleId(feuilleId);
    }
}
