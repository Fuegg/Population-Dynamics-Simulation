/**
 * Classe principale pour tester le modèle simplifié de population de lapins.
 * Crée et exécute trois simulations avec différentes conditions initiales.
 */
public class Main{

    /**
     * Point d'entrée du programme.
     * Exécute trois simulations de populations avec différentes configurations initiales.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args){
        LapinsPopu popu1 = new LapinsPopu(1,0,12);
        LapinsPopu popu2 = new LapinsPopu();
        LapinsPopu popu3 = new LapinsPopu(2,1,12);
        popu1.LapinsSimu();
        popu2.LapinsSimu();
        popu3.LapinsSimu();
    }
}