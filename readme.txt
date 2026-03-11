Quentin LE GUERANNIC              
Lotyé NASSOURY 
Lucas YVIN                
Enzo ROLANDIN 
Célestin ROY                                   
Igore KOUAMEN


# 📊 Projet Génie Logiciel : Moteur Géométrique SVG & Visualisation de Données

---

## Fonctionnalités Principales

Le projet est divisé en deux packages principaux :

### 1. Moteur Géométrique (`fr.univrennes.istic.l2gen.geometrie`)
Une API robuste pour créer et manipuler des formes géométriques.
Formes supportées :** Point, Ligne, Triangle, Rectangle, Carre, Cercle, Polygone, Secteur, Pentagone.
Transformations (Immutabilité) :** Déplacement (`deplacer`), redimensionnement (`redimensionner`), rotation (`tourner`), alignement et colorisation .
Pattern Composite :** La classe `Groupe` permet d'assembler des formes et d'appliquer des transformations à l'ensemble de manière transparente.
Rendu SVG :** Chaque forme implémente le contrat `enSVG()` pour générer sa propre balise XML polymorphique.

### 2. Visualisation de Données (`fr.univrennes.istic.l2gen.visustats`)
Un outil de génération de graphiques reposant sur le moteur géométrique.
Types de diagrammes :** Diagramme en Barres (`DiagBarres`), Diagramme en Colonnes (`DiagColonnes`), et Diagramme en Camembert (`DiagCamemberts`) .
Agencement intelligent :** Utilisation de la classe `Faisceau` pour empiler ou aligner les données.
Génération dynamique :** Lecture de données depuis un fichier CSV (ex: Émissions de CO2) pour produire une page HTML/SVG prête à être affichée dans un navigateur .

---

## Concepts de Génie Logiciel Appliqués

Ce projet met en pratique des concepts fondamentaux d'architecture et de qualité logicielle :
Développement Orienté Objet :** Encapsulation, Polymorphisme (via l'interface `IForme`), et Immutabilité.
Test Driven Development (TDD) :** Développement piloté par les tests avec JUnit 4. Les tests ont été écrits avant le code pour garantir l'absence de régression .
Conception par Contrat (DbC) :** Utilisation stricte des préconditions (`@requires`) et postconditions (`@ensures`) dans la Javadoc. Implémentation de programmation défensive (`IllegalArgumentException`) validée par des tests aux limites .
Travail Collaboratif :** Gestion de version avancée avec Git et GitLab (Branches, Merge, résolution de conflits).

---

## 📁 Structure du Projet

📂 tp-gen
 ┣ 📂 lib
 ┣ 📂 src/fr/univrennes/istic/l2gen
 ┃ ┣ 📂 geometrie      # Classes du moteur 2D (IForme, Triangle, Groupe...)
 ┃ ┣ 📂 visustats      # Classes des graphiques (IDataVisualiseur, Camembert...)
 ┃ ┗ 📜 App.java         # Démonstrateur principal (Lecture CSV -> SVG)
 ┣ 📂 test/fr/univrennes/istic/l2gen
 ┃ ┣ 📂 geometrie      # Tests unitaires JUnit (TDD)
 ┃ ┣ 📂 visustats      # Tests unitaires JUnit (TDD)
 ┃ ┗ 📜 Test.java      # Tests unitaires
 ┣ 📜 Camembert.svg    # Rendu SVG Camembert
 ┣ 📜 Formes.svg       # Rendu SVG Formes
 ┣ 📜 README.md        # README
 ┗ 📜 README.txt       # README

https://www.canva.com/design/DAHC-LHKdUM/pKL0qtrjgnMo9l0xmWptkQ/edit?fbclid=PAVERFWAQU3KZleHRuA2FlbQIxMABzcnRjBmFwcF9pZA8xMjQwMjQ1NzQyODc0MTQAAadj-PKFV8-LMAU5sNl5MMzMz2IzTat-9BBDG6ULKhYPOOeK5L6s3It7Do5E7w_aem_OyHn_dq4Sc0BU15NmyhxrQ

