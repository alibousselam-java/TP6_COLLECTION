package Partie1_ArrayList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class main {
    public static void main(String[] args) {
        ArrayList<Etudiant> etudiants = new ArrayList<>();

        
        etudiants.add(new Etudiant(1, "Ali", 12.5));
        etudiants.add(new Etudiant(2, "Sara", 15.0));
        etudiants.add(new Etudiant(3, "Omar", 10.0));
        etudiants.add(new Etudiant(4, "Nadia", 17.5));
        etudiants.add(new Etudiant(5, "Youssef", 13.0));

        System.out.println("Liste des étudiants :");
        for (Etudiant e : etudiants) {
            System.out.println(e);
        }

        
        String nomRecherche = "Sara";
        for (Etudiant e : etudiants) {
            if (e.getNom().equalsIgnoreCase(nomRecherche)) {
                System.out.println("Étudiant trouvé : " + e);
            }
        }

        int idSupprimer = 3;
        etudiants.removeIf(e -> e.getId() == idSupprimer);

        
        etudiants.sort(Comparator.comparingDouble(Etudiant::getMoyenne));

        System.out.println("\nÉtudiants triés par moyenne croissante :");
        for (Etudiant e : etudiants) {
            System.out.println(e);
        }


        Etudiant meilleur = Collections.max(etudiants, Comparator.comparingDouble(Etudiant::getMoyenne));
        System.out.println("\nÉtudiant avec la meilleure moyenne : " + meilleur);
    }
}