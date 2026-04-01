#!/bin/bash

echo "🚀 Configuration de l'environnement de développement..."

# Création du dossier lib s'il n'existe pas
mkdir -p lib

# Téléchargement de JUnit 4 et Hamcrest (nécessaires pour vos tests TDD)
echo "📦 Téléchargement de JUnit 4.13.2..."
curl -s -L -o lib/junit-4.13.2.jar https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
echo "📦 Téléchargement de Hamcrest Core 1.3..."
curl -s -L -o lib/hamcrest-core-1.3.jar https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar

echo "✅ Environnement prêt ! Les bibliothèques de test sont dans le dossier lib/."