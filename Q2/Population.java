import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant une population de lapins.
 * Gère la simulation de l'évolution de la population avec reproduction,
 * vieillissement et éventuellement prédation.
 */
public class Population {

  private List<Lapins> lapins;
  private PredationModel predationModel;

  /**
   * Constructeur par défaut créant une population vide sans prédation.
   */
  public Population() {
      lapins = new ArrayList<>();
      this.predationModel = null;
  }

  /**
   * Constructeur créant une population vide avec un modèle de prédation.
   * 
   * @param predationModel Le modèle de prédation à appliquer (null si pas de prédation)
   */
  public Population(PredationModel predationModel) {
      lapins = new ArrayList<>();
      this.predationModel = predationModel;
  }

  /**
   * Initialise la population avec un couple de lapins adultes (8 mois).
   * Un mâle et une femelle sont ajoutés à la population.
   */
  public void initialiserCouple() {
    lapins.add(new Lapins(8, Lapins.Sexe.MALE)); // 8 mois : adultes
    lapins.add(new Lapins(8, Lapins.Sexe.FEMELLE));
  }

  /**
   * Ajoute un lapin à la population.
   * 
   * @param l Le lapin à ajouter
   */
  public void ajouterLapin(Lapins l) { lapins.add(l); }

  /**
   * Fait vieillir tous les lapins de la population d'une année.
   * Les lapins morts sont retirés de la population.
   */
  public void vieillirPopulation() {
    for (Lapins l : lapins) {
      l.veillirUnAn();   
    }
    lapins.removeIf(l -> !l.estVivant());
  }

  /**
   * Simule la reproduction annuelle de la population.
   * Chaque femelle mature produit un nombre de portées aléatoire,
   * avec 3 à 6 petits par portée. Le sexe de chaque petit est déterminé aléatoirement.
   */
  public void reproduction() {
    List<Lapins> nouveaux = new ArrayList<>();

    for (Lapins l : lapins) {
      if (l.estVivant() && l.getSexe() == Lapins.Sexe.FEMELLE &&
          l.getAge() >= l.getAgeMaturiteSexuelle()) {

        int nbPortees = l.getNbPorteesCetteAnnee();
        for (int i = 0; i < nbPortees; i++) {
          int nbPetits = GenRandom.RNG.nextInt(4) + 3; // 3 à 6
          for (int j = 0; j < nbPetits; j++) {
            Lapins.Sexe sexeBebe;
            if (GenRandom.RNG.nextDouble() < 0.5) {
                sexeBebe = Lapins.Sexe.MALE;
            } else {
                sexeBebe = Lapins.Sexe.FEMELLE;
            }
            nouveaux.add(new Lapins(0, sexeBebe));
          }
        }
      }
    }
    lapins.addAll(nouveaux);
  }

  /**
   * Simule une année complète pour la population.
   * Effectue dans l'ordre : reproduction, prédation, vieillissement.
   * Affiche la taille de la population à la fin de l'année.
   * 
   * @param annee Le numéro de l'année simulée
   */
  public void simulerAnnee(int annee) {
    reproduction();        // une fois par an
    appliquerPredation();
    vieillirPopulation();
  
    lapins.removeIf(l -> !l.estVivant());
  
    System.out.println("Année " + annee + " : population = " + lapins.size());
  }

  /**
   * Applique le modèle de prédation à la population.
   * Chaque lapin a une probabilité d'être tué par un prédateur,
   * dépendant de la taille de la population et de l'âge du lapin.
   * Ne fait rien si aucun modèle de prédation n'est défini.
   */
  private void appliquerPredation() {
    if (predationModel == null){ // ça évite de faire la fonction inutilement
        return;
    }

    int N = lapins.size();

    for (Lapins l : lapins) {
        if (!l.estVivant()){
            continue;
        }

        double pPred = predationModel.getPredationProbability(l, N);

        if (GenRandom.RNG.nextDouble() < pPred) {
          l.setEstVivant(false); // mort par prédation
      }
    }
  }


  /**
   * Retourne la taille actuelle de la population.
   * 
   * @return Le nombre de lapins vivants dans la population
   */
  public int taille() { return lapins.size(); }

}
