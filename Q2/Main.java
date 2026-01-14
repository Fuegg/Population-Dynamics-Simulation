import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Classe principale pour exécuter les simulations de population de lapins.
 * Exécute trois expériences :
 * 1. Sans prédateur pendant 7 ans
 * 2. Avec prédateur pendant 7 ans
 * 3. Avec prédateur pendant 17 ans
 * Les résultats sont exportés dans des fichiers CSV.
 */
public class Main {

    /**
     * Point d'entrée du programme.
     * Exécute les simulations et exporte les résultats.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     * @throws IOException Si une erreur d'écriture de fichier survient
     */
    public static void main(String[] args) throws IOException {

        final int NB_RUNS = 30;

        // EXPERIENCE 1 : Sans prédateur (7 ans)

        int dureeSansPred = 7;
        int[] popFinaleSansPred = new int[NB_RUNS];

        try (PrintWriter pw = new PrintWriter(new FileWriter("sans_pred.csv"))) {
            pw.println("annee,run,population");

            for (int r = 0; r < NB_RUNS; r++) {
                Population pop = new Population();
                pop.initialiserCouple();

                for (int an = 1; an <= dureeSansPred; an++) {
                    pop.simulerAnnee(an);
                    pw.println(an + "," + r + "," + pop.taille());
                }

                popFinaleSansPred[r] = pop.taille();

            }
        }

        System.out.println("\n=== EXPÉRIENCE 1 : Sans prédateur (7 ans) ===");
        afficherStats(popFinaleSansPred);

        // EXPERIENCE 2 : Avec prédateur (7 ans)

        int dureeAvecPred = 7;
        int[] popFinaleAvecPred7 = new int[NB_RUNS];
        double alpha = 0.0005;
        double pMax  = 0.4;
        PredationModel predation = new PredationModel(alpha, pMax);

        try (PrintWriter pw = new PrintWriter(new FileWriter("avec_pred_7ans.csv"))) {
            pw.println("annee,run,population");

            for (int r = 0; r < NB_RUNS; r++) {
                Population pop = new Population(predation);
                pop.initialiserCouple();

                for (int an = 1; an <= dureeAvecPred; an++) {
                    pop.simulerAnnee(an);
                    pw.println(an + "," + r + "," + pop.taille());
                }
                popFinaleAvecPred7[r] = pop.taille();
            }
        }

        System.out.println("\n=== EXPÉRIENCE 2 : Avec prédateur (7 ans) ===");
        afficherStats(popFinaleAvecPred7);

        // EXPERIENCE 3 : Avec prédateur (17 ans)

        dureeAvecPred = 17;
        int[] popFinaleAvecPred17 = new int[NB_RUNS];

        try (PrintWriter pw = new PrintWriter(new FileWriter("avec_pred_17ans.csv"))) {
            pw.println("annee,run,population");

            for (int r = 0; r < NB_RUNS; r++) {
                Population pop = new Population(predation);
                pop.initialiserCouple();

                for (int an = 1; an <= dureeAvecPred; an++) {
                    pop.simulerAnnee(an);
                    pw.println(an + "," + r + "," + pop.taille());
                }
                popFinaleAvecPred17[r] = pop.taille();
            }
        }
    System.out.println("\n=== EXPÉRIENCE 1 : Sans prédateur (7 ans) ===");
    afficherStats(popFinaleSansPred);

    System.out.println("\n=== EXPÉRIENCE 2 : Avec prédateur (7 ans) ===");
    afficherStats(popFinaleAvecPred7);

    System.out.println("\n=== EXPÉRIENCE 3 : Avec prédateur (17 ans) ===");
    afficherStats(popFinaleAvecPred17);
    }


    
    /**
     * Affiche les statistiques descriptives d'un ensemble de données.
     * Calcule et affiche la moyenne, l'écart-type et l'intervalle de confiance à 95%.
     * 
     * @param data Tableau d'entiers contenant les données à analyser
     */
    static void afficherStats(int[] data) {
        int n = data.length;

        // moy
        double somme = 0.0;
        for (int x : data) somme += x;
        double moyenne = somme / n;

        // Ecart type
        double variance = 0.0;
        for (int x : data) {
            variance += (x - moyenne) * (x - moyenne);
        }
        variance /= (n - 1);
        double ecartType = Math.sqrt(variance);

        // 95 % Ic
        double z = 1.96; // loi normale
        double rayon = z * ecartType / Math.sqrt(n);

        System.out.println("Moyenne = " + moyenne);
        System.out.println("Ecart-type = " + ecartType);
        System.out.println("IC 95% = [" 
            + (moyenne - rayon) + " ; " 
            + (moyenne + rayon) + "]");
    }

}
