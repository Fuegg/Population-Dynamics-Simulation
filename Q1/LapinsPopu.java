/**
 * Modèle simplifié de population de lapins basé sur la suite de Fibonacci.
 * Simule l'évolution d'une population par couples (jeunes et adultes) sur plusieurs mois.
 * Les jeunes deviennent adultes après un mois, et chaque couple adulte produit un couple jeune.
 */
public class LapinsPopu {
    private long nbJeunes; // nombre de couples jeunes
    private long nbAdultes; // nombre de couples adultes
    private int nbMois; // nombre de mois maximums
    
    /**
     * Constructeur avec paramètres.
     * 
     * @param nbJeunes Nombre initial de couples jeunes
     * @param nbAdultes Nombre initial de couples adultes
     * @param nbMois Nombre de mois à simuler
     */
    LapinsPopu(int nbJeunes, int nbAdultes,int nbMois){ // constructeur avec params
        this.nbJeunes = nbJeunes;
        this.nbAdultes = nbAdultes;
        this.nbMois = nbMois;
    }

    /**
     * Constructeur par défaut.
     * Initialise avec 1 couple jeune, 0 couple adulte, sur 12 mois.
     */
    LapinsPopu(){ 
        this.nbJeunes = 1;
        this.nbAdultes = 0;      
        this.nbMois = 12;  
    }

    /**
     * Exécute la simulation de l'évolution de la population.
     * Affiche pour chaque mois le nombre de couples jeunes, adultes et le total.
     * Utilise le modèle de Fibonacci : les jeunes deviennent adultes,
     * les adultes produisent de nouveaux couples jeunes.
     */
    public void LapinsSimu(){ // simulation

        // init
        int mois;
        long jeunesActu = this.nbJeunes; 
        long adultesActu = this.nbAdultes; 
        long total = jeunesActu + adultesActu; 
        long nouveauxJeunes; 
        long nouveauxAdultes;

        // affichage par def
        System.out.printf("%-5s %-15s %-15s %-15s%n", "Mois", "Jeunes", "Adultes", "Total");

        // algo fibo
        for (mois = 1; mois <= this.nbMois; mois++) { // pour chaque mois faire
            total = jeunesActu + adultesActu;
            System.out.printf("%-5d %-15d %-15d %-15d%n", mois, jeunesActu, adultesActu, total); //affichage de la popu actuelle

            // evolution du mois suivant
            nouveauxJeunes = adultesActu; // chaque adulte produit un couple jeune
            nouveauxAdultes = jeunesActu; // les jeunes deviennent adultes

            // maj pour le mois suivant
            jeunesActu = nouveauxJeunes;
            adultesActu = adultesActu + nouveauxAdultes;
        }
    }

}
