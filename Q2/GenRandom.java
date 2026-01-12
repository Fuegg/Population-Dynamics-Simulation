import org.apache.commons.math3.random.MersenneTwister;

/**
 * Classe utilitaire pour la génération de nombres aléatoires.
 * Utilise un générateur MersenneTwister avec une graine fixe pour la reproductibilité.
 */
public class GenRandom {
    /**
     * Générateur de nombres aléatoires partagé pour toute la simulation.
     * Initialisé avec la graine 1 pour garantir des résultats reproductibles.
     */
    public static final MersenneTwister RNG = new MersenneTwister(1);
}