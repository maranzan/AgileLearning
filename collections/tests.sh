#!/bin/bash

# Vérifie si Ant est installé
if ! command -v ant &> /dev/null
then
    echo "Ant n'est pas installé. Veuillez l'installer pour exécuter les tests."
    exit 1
fi

# Vérifie si l'argument -d est passé
if [ "$1" = "-d" ]; then
    echo "Lancement des tests avec l'option -d..."
    ant testsD
else
    echo "Lancement des tests standard..."
    ant tests
fi

# Vérifie le statut de sortie de la commande ant
if [ $? -eq 0 ]; then
    echo "Les tests se sont exécutés avec succès."
else
    echo "Échec de l'exécution des tests."
    exit 1
fi
