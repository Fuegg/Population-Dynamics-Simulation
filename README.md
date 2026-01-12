# TP4 - Simulation de Population de Lapins

Projet de simulation de l'évolution d'une population de lapins avec différents modèles.

## Description

Ce projet contient deux approches de simulation :

- **Q1** : Modèle simplifié basé sur la suite de Fibonacci (couples de lapins)
- **Q2** : Modèle avancé avec simulation individuelle, reproduction, vieillissement et prédation

## Prérequis

### Pour Q1 et Q2 (Java)
- Java JDK 8 ou supérieur
- Apache Commons Math 3 (inclus dans le classpath)

### Pour Q2 (Visualisation Python)
- Python 3.x
- pandas
- matplotlib
- numpy

## Exécution

### Q1 - Modèle Fibonacci

```bash
cd Q1
javac *.java
java Main
```

Le programme affiche l'évolution de trois populations sur 12 mois.

### Q2 - Modèle Complet

#### 1. Compiler les fichiers Java

Sur Linux :

```bash
javac -cp .:commons-math3-3.6.1.jar *.java
```

Sur Windows :

```bash
javac -cp ".;commons-math3-3.6.1.jar" *.java
```

#### 2. Exécuter la simulation

Sur Linux :
```bash
java -cp .:commons-math3-3.6.1.jar Main
```

Sur Windows :
```bash
java -cp ".;commons-math3-3.6.1.jar" Main
```

Cela génère trois fichiers CSV :
- `sans_pred.csv` - Population sans prédateur (7 ans)
- `avec_pred_7ans.csv` - Population avec prédateur (7 ans)
- `avec_pred_17ans.csv` - Population avec prédateur (17 ans)

#### 3. Visualiser les résultats

```bash
python graph.py
```

Affiche trois graphiques avec intervalles de confiance à 95%.

## Auteur

Lucas Chanet
