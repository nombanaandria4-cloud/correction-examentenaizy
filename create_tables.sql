DROP TABLE IF EXISTS note CASCADE;
DROP TABLE IF EXISTS regle_parametre CASCADE;
DROP TABLE IF EXISTS feuille CASCADE;
DROP TABLE IF EXISTS correcteur CASCADE;
DROP TABLE IF EXISTS candidat CASCADE;
DROP TABLE IF EXISTS matiere CASCADE;
DROP TABLE IF EXISTS operateur CASCADE;
DROP TABLE IF EXISTS resolution CASCADE;

-- Création de la table operateur
CREATE TABLE operateur (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    description VARCHAR(100)
);

-- Création de la table resolution
CREATE TABLE resolution (
    id BIGSERIAL PRIMARY KEY,
    nom VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200)
);

-- Création de la table matiere
CREATE TABLE matiere (
    id BIGSERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL UNIQUE
);

-- Création de la table candidat
CREATE TABLE candidat (
    id BIGSERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL
);

-- Création de la table correcteur
CREATE TABLE correcteur (
    id BIGSERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

-- Création de la table feuille
CREATE TABLE feuille (
    id BIGSERIAL PRIMARY KEY,
    id_candidat BIGINT NOT NULL,
    id_matiere BIGINT NOT NULL,
    FOREIGN KEY (id_candidat) REFERENCES candidat(id),
    FOREIGN KEY (id_matiere) REFERENCES matiere(id)
);

-- Création de la table regle_parametre
CREATE TABLE regle_parametre (
    id BIGSERIAL PRIMARY KEY,
    id_matiere BIGINT NOT NULL,
    id_operateur BIGINT NOT NULL,
    seuil DECIMAL(5,2),
    id_resolution BIGINT NOT NULL,
    FOREIGN KEY (id_matiere) REFERENCES matiere(id),
    FOREIGN KEY (id_operateur) REFERENCES operateur(id),
    FOREIGN KEY (id_resolution) REFERENCES resolution(id)
);

-- Création de la table note
CREATE TABLE note (
    id BIGSERIAL PRIMARY KEY,
    id_feuille BIGINT NOT NULL,
    id_correcteur BIGINT NOT NULL,
    valeur_note DECIMAL(5,2) NOT NULL,
    FOREIGN KEY (id_feuille) REFERENCES feuille(id),
    FOREIGN KEY (id_correcteur) REFERENCES correcteur(id)
);
