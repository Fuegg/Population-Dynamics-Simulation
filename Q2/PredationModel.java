/**
 * Modèle de prédation pour une population de lapins.
 * Calcule la probabilité de prédation en fonction de la taille de la population
 * et des caractéristiques individuelles (jeunes et vieux plus vulnérables).
 */
public class PredationModel {

    private double alpha;  // intensité de la prédation
    private double pMax;   // saturation

    /**
     * Constructeur du modèle de prédation.
     * 
     * @param alpha Intensité de la prédation (coefficient multiplicateur)
     * @param pMax Probabilité maximale de prédation (saturation)
     */
    public PredationModel(double alpha, double pMax) {
        this.alpha = alpha;
        this.pMax = pMax;
    }

    /**
     * Calcule la probabilité de base de prédation en fonction de la taille de la population.
     * La probabilité augmente avec la taille de la population mais sature à pMax.
     * 
     * @param populationSize La taille actuelle de la population
     * @return La probabilité de base de prédation (entre 0 et pMax)
     */
    public double getBasePredationProbability(int populationSize) {
        return Math.min(pMax, alpha * populationSize);
    }

    /**
     * Calcule la probabilité de prédation pour un lapin spécifique.
     * Applique des modificateurs selon l'âge : les jeunes (<12 mois) sont 2x plus vulnérables,
     * les vieux (>96 mois) sont 1.5x plus vulnérables.
     * 
     * @param l Le lapin concerné
     * @param populationSize La taille actuelle de la population
     * @return La probabilité de prédation pour ce lapin (entre 0 et 1)
     */
    public double getPredationProbability(Lapins l, int populationSize) {
        double p = getBasePredationProbability(populationSize);

        // on fait une predation ciblée (plus proche de ce qu'il se passe réellment)
        if (l.getAge() < 12) {          // jeunes
            p *= 2.0;
        } else if (l.getAge() > 96) {   // vieux (> 8 ans)
            p *= 1.5;
        }

        return Math.min(1.0, p);
    }
}
