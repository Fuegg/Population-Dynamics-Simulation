"""Module de visualisation des simulations de population de lapins.

Ce script génère des graphiques montrant l'évolution de la population de lapins
avec des intervalles de confiance à 95%. Il traite les données de trois expériences :
- Sans prédateur (7 ans)
- Avec prédateur (7 ans)  
- Avec prédateur (17 ans)
"""

import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

def plot_population_with_ic(file, title):
    """Trace l'évolution de la population avec intervalle de confiance.
    
    Lit les données d'un fichier CSV contenant les résultats de simulation,
    calcule la moyenne et l'intervalle de confiance à 95% pour chaque année,
    puis affiche le graphique avec une zone d'incertitude.
    
    Args:
        file (str): Chemin du fichier CSV contenant les colonnes 'annee', 'run', 'population'
        title (str): Titre du graphique à afficher
        
    Note:
        - Utilise une distribution normale (z=1.96) pour l'IC à 95%
    """
    df = pd.read_csv(file)
    years = sorted(df['annee'].unique())
    means = []
    ci_lower = []
    ci_upper = []

    for y in years:
        pop_y = df[df['annee'] == y]['population']
        mean = pop_y.mean()
        std = pop_y.std(ddof=1)
        n = len(pop_y)
        z = 1.96  # 95% IC
        margin = z * std / np.sqrt(n)

        means.append(mean)
        ci_lower.append(mean - margin)
        ci_upper.append(mean + margin)

    plt.fill_between(years, ci_lower, ci_upper, color='skyblue', alpha=0.3, label="IC 95%")
    plt.plot(years, means, color='blue', marker='o', label="Moyenne")
    plt.title(title)
    plt.xlabel("Année")
    plt.ylabel("Population")
    plt.legend()
    plt.grid(True)
    plt.ylim(0, max(ci_upper)*1.1)  

# Graphique 1 : Simulation sans prédateur
plt.figure(figsize=(8,6))
plot_population_with_ic("sans_pred.csv", "Population sans prédateur (7 ans)")
plt.show()  # Affiche la première fenêtre

# Graphique 2 : Simulation avec prédateur sur 7 ans
plt.figure(figsize=(8,6))
plot_population_with_ic("avec_pred_7ans.csv", "Population avec prédateur (7 ans)")
plt.show()  # Affiche la deuxième fenêtre

# Graphique 3 : Simulation avec prédateur sur 17 ans
plt.figure(figsize=(8,6))
plot_population_with_ic("avec_pred_17ans.csv", "Population avec prédateur (17 ans)")
plt.show()  # Affiche la troisième fenêtre


plt.tight_layout()
