import org.apache.commons.math3.random.MersenneTwister;

public class Lapins {
  private static int compteurID = 0;
  private final int id;
  private int ageMois;
  private boolean estVivant;
  private int tailleMoyPortee;
  private Sexe sexe;
  private static final double TAUX_SURVIE_ADULTE = 0.60;
  private static final double TAUX_SURVIE_JEUNE = 0.35;
  private static final int AGE_MAX = 180; // = 15 ans
  private int ageMaturiteSexuelleEnMois;
  private static final MersenneTwister rand = GenRandom.RNG;

  public enum Sexe { MALE, FEMELLE }

  /**
   * Constructeur de la classe Lapins.
   * Crée un nouveau lapin avec un âge et un sexe donnés.
   * 
   * @param ageMois L'âge du lapin en mois
   * @param sexe Le sexe du lapin (MALE ou FEMELLE)
   */
  public Lapins(int ageMois, Sexe sexe) {
    this.id = compteurID++;
    this.ageMois = ageMois;
    this.sexe = sexe;
    this.estVivant = true;
    this.tailleMoyPortee = rand.nextInt(4) + 3;           // 3 à 6
    this.ageMaturiteSexuelleEnMois = rand.nextInt(4) + 5; // 5 à 8 mois
  }

  /**
   * Tire aléatoirement le nombre de portées par an selon une distribution de probabilité.
   * Les valeurs possibles vont de 3 à 9 portées par an.
   * 
   * @return Le nombre de portées par an
   */
  private int tirerPorteeParAn() {
    int[] valeurs = {3, 4, 5, 6, 7, 8, 9};
    double[] proba = {0.05, 0.10, 0.25, 0.30, 0.20, 0.07, 0.03};
    double r = rand.nextDouble();
    double cumul = 0.0;
    for (int i = 0; i < valeurs.length; i++) {
      cumul += proba[i];
      if (r < cumul)
        return valeurs[i];
    }
    return 6; // valeur par défaut
  }

  /**
   * Simule la mort du lapin en fonction de son âge.
   * Le taux de survie dépend de si le lapin est jeune (35%) ou adulte (60%).
   * Pour les lapins de plus de 10 ans, le taux de survie diminue de 10% par année supplémentaire.
   */
  private void simuMort() {
    if (this.estVivant) {
      double probaSurvie;
      double tirage;

      if (this.ageMois < this.ageMaturiteSexuelleEnMois) {
        probaSurvie = TAUX_SURVIE_JEUNE;
      } else {
        probaSurvie = TAUX_SURVIE_ADULTE;
      }

        if (this.ageMois >= 120) {
          int anneesSup = (this.ageMois / 12) - 10;
          probaSurvie -= 0.10 * anneesSup;
          if (probaSurvie < 0)
            probaSurvie = 0;
        }

        tirage = rand.nextDouble(); // entre 0 et 1
        if (tirage > probaSurvie) {
          this.estVivant = false;
        }
      
    }
  }

  /**
   * Retourne l'identifiant unique du lapin.
   * 
   * @return L'ID du lapin
   */
  public int getId() { return this.id; }
  
  /**
   * Retourne l'âge du lapin en mois.
   * 
   * @return L'âge en mois
   */
  public int getAge() { return this.ageMois; }
  
  /**
   * Retourne le sexe du lapin.
   * 
   * @return Le sexe (MALE ou FEMELLE)
   */
  public Sexe getSexe() { return this.sexe; }
  
  /**
   * Indique si le lapin est vivant.
   * 
   * @return true si le lapin est vivant, false sinon
   */
  public boolean estVivant() { return this.estVivant; }
  
  /**
   * Retourne l'âge de maturité sexuelle du lapin en mois.
   * 
   * @return L'âge de maturité sexuelle en mois
   */
  public int getAgeMaturiteSexuelle() { return this.ageMaturiteSexuelleEnMois; }
  
  /**
   * Retourne le nombre de portées que la lapine aura cette année.
   * Le nombre est tiré aléatoirement selon une distribution de probabilité.
   * 
   * @return Le nombre de portées pour l'année
   */
  public int getNbPorteesCetteAnnee() {
      return tirerPorteeParAn(); 
  }

  /**
   * Met à jour l'état de vie du lapin.
   * 
   * @param etat true si le lapin doit être considéré vivant, false sinon
   */
  public void setEstVivant(boolean etat) {
    this.estVivant = etat;
  }
  
  /**
   * Fait vieillir le lapin d'un mois et simule sa mort potentielle.
   */
  public void veillir() {
    this.ageMois++;
    simuMort();
  }

  /**
   * Fait vieillir le lapin d'une année (12 mois) et simule sa mort potentielle.
   */
  public void veillirUnAn() {
    this.ageMois += 12; // vieillir d'un an
    simuMort();         
  }

  /**
   * Retourne une représentation textuelle du lapin.
   * 
   * @return Une chaîne contenant l'ID, le sexe, l'âge et l'état vivant/mort du lapin
   */
  @Override
  public String toString() {
    return "Lapin #" + id + " [" + sexe + ", âge=" + ageMois +
        ", vivant=" + estVivant + "]";
  }
}
