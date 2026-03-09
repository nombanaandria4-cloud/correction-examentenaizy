# 📚 Système de Calcul de Notes

Un projet Spring Boot simple pour calculer les notes finales des élèves.

## 🎯 Objectif

Permettre de calculer la note finale d'un élève pour une matière donnée.

## 🚀 Comment lancer le projet

1. **Compiler le projet** :
   ```bash
   mvn clean
   ```

2. **Démarrer l'application** :
   ```bash
   mvn spring-boot:run
   ```

3. **Accéder à l'application** :
   Ouvrez votre navigateur et allez sur :
   ```
   http://localhost:8090/correction/
   ```

## 💻 Comment ça marche

### 1. Interface Web
- **Champ ID Élève** : Entrez l'identifiant numérique de l'élève
- **Champ ID Matière** : Entrez l'identifiant numérique de la matière  
- **Bouton Calculer** : Cliquez pour obtenir la note finale

### 2. Le Calcul
Le système :
1. Cherche la feuille d'examen correspondant à l'élève et la matière
2. Vérifie qu'il y a au moins 2 notes (pour un calcul significatif)
3. Calcule la **moyenne simple** des notes
4. Affiche le résultat

## 📁 Structure du projet

```
src/
├── main/
│   ├── java/com/correction/
│   │   ├── controller/     # Contrôleurs web
│   │   ├── entity/        # Entités de la base de données
│   │   ├── repository/    # Accès aux données
│   │   └── service/       # Logique métier
│   └── resources/
│       ├── templates/     # Pages HTML
│       └── application.properties  # Configuration
```

## 🔧 Configuration

- **Port** : 8081
- **Contexte** : `/correction`
- **Base de données** : H2 (en mémoire, pour le développement)

## 📝 Pour les débutants

### Contrôleur (`NoteController.java`)
- Reçoit les requêtes web
- Appelle les services pour les calculs
- Affiche les pages HTML

### Service (`NoteService.java`)  
- Contient la logique de calcul
- Calcule la moyenne des notes
- Vérifie les conditions

### Template (`calcul-note.html`)
- Page web visible par l'utilisateur
- Formulaire de saisie
- Affichage des résultats

## 🎨 Fonctionnalités simplifiées

Pour faciliter la compréhension :
- ✅ Calcul par moyenne simple
- ✅ Interface minimaliste
- ✅ Code commenté étape par étape
- ❌ Pas de règles complexes
- ❌ Pas d'API avancées

## 🛠️ Technologies utilisées

- **Spring Boot** : Framework Java
- **Thymeleaf** : Moteur de templates HTML
- **Bootstrap** : Style CSS
- **H2** : Base de données embarquée
- **Maven** : Gestion de dépendances
