# 📚 Système de Calcul de Notes avec PostgreSQL

## 🎯 Objectif

Permettre de calculer la note finale d'un élève pour une matière donnée selon des règles paramétrables.

## 🗄️ Structure de la base de données

### Tables principales :
- **matiere** : Liste des matières
- **candidat** : Liste des élèves
- **correcteur** : Liste des correcteurs
- **feuille** : Feuilles d'examen (candidat + matière)
- **note** : Notes attribuées (feuille + correcteur + valeur)
- **operateur** : Types de calcul (MOYENNE, MAX, MIN, ECART)
- **resolution** : Résolutions possibles (PREMIER, DEUXIEME, TROISIEME, MOYENNE)
- **regle_parametre** : Règles par matière (matière + opérateur + seuil + résolution)

## 🧮 Logique de calcul

### 5 cas possibles pour déterminer la note finale :

1. **Notes identiques** : Si tous les correcteurs donnent la même note → cette note
2. **Opérateur MOYENNE** : Calcul de la moyenne de toutes les notes
3. **Opérateur MAX** : Prendre la note la plus élevée
4. **Opérateur MIN** : Prendre la note la plus basse
5. **Opérateur ECART** : Calcul basé sur la somme des différences

### Méthode ECART :
```
Exemple : C1=12, C2=14, C3=15
d1 = |12-14| = 2
d2 = |14-15| = 1  
d3 = |15-12| = 3
écart_total = 2 + 1 + 3 = 6

Si écart_total > seuil → appliquer résolution
Sinon → prendre la moyenne
```

## 🚀 Installation

### 1. Prérequis
- PostgreSQL installé et démarré
- Java 21+
- Maven 3.6+

### 2. Configurer PostgreSQL
```sql
-- Créer la base de données
CREATE DATABASE correction_db;

-- Créer l'utilisateur (si nécessaire)
CREATE USER postgres WITH PASSWORD 'postgres';
GRANT ALL PRIVILEGES ON DATABASE correction_db TO postgres;
```

### 3. Initialiser les données
```bash
# Exécuter le script SQL dans PostgreSQL
psql -h localhost -U postgres -d correction_db -f init_postgresql.sql
```

### 4. Lancer l'application
```bash
mvn clean
mvn spring-boot:run
```

### 5. Accéder à l'interface
Ouvrir : `http://localhost:8090/correction/notes/calcul`

## 📊 Exemples de test

| Élève | Matière | Notes | Règle | Résultat |
|-------|---------|--------|-------|----------|
| Alice (ID 1) | Maths (ID 1) | 12, 14, 15 | Écart > 3 → MAX | **15.00** |
| Bob (ID 2) | Maths (ID 1) | 10, 11, 10 | Notes identiques | **10.00** |
| Claire (ID 3) | Physique (ID 2) | 15, 16 | Toujours MOYENNE | **15.50** |
| Bob (ID 2) | Info (ID 3) | 13, 18, 14 | Écart > 5 → DEUXIEME | **14.00** |
| Emma (ID 5) | Chimie (ID 4) | 11, 14 | Toujours MIN | **11.00** |

## 🔧 Configuration des règles

Les règles sont configurées dans la table `regle_parametre` :

```sql
-- Mathématiques : si écart > 3, prendre la note la plus haute
INSERT INTO regle_parametre (id_matiere, id_operateur, seuil, id_resolution) 
SELECT m.id, o.id, 3.0, r.id 
FROM matiere m, operateur o, resolution r 
WHERE m.nom = 'Mathématiques' AND o.code = 'MAX' AND r.nom = 'PREMIER';
```

## 📝 Pour les débutants

### Structure du code :
- **Entity** : Classes Java qui représentent les tables
- **Repository** : Accès aux données (CRUD)
- **Service** : Logique métier (calcul des notes)
- **Controller** : Interface web (JSP)
- **JSP** : Pages web avec formulaire

### Flux de calcul :
1. Récupérer les notes de la feuille
2. Vérifier si toutes les notes sont identiques
3. Récupérer la règle de la matière
4. Appliquer l'opérateur selon la règle
5. Retourner la note finale

## 🛠️ Technologies

- **Spring Boot 3.x** : Framework Java
- **PostgreSQL** : Base de données
- **JPA/Hibernate** : ORM
- **JSP + JSTL** : Vues web
- **CSS personnalisé** : Style
- **Maven** : Gestion de projet
