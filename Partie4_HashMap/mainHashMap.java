package Partie4_HashMap;
import java.util.*;

public class mainHashMap {

	public static void main(String[] args) {
		HashMap<String,Double> etudientnote = new HashMap<>();
		
		etudientnote.put("ali",17.0);
		etudientnote.put("karim ",20.0);
		etudientnote.put("YAHYA Ibn Main ",19.9);
		etudientnote.put("Soufian thawri ",19.5);
		etudientnote.put("Maryam",17.0);
		etudientnote.put("zahra ",18.0);
		
		// 3. Afficher toutes les notes
        System.out.println("Liste des notes :");

        for (String nom : etudientnote.keySet()) {
            System.out.println(nom + " : " + etudientnote.get(nom));
        }
        
        String rechercher = "ak";
        if (etudientnote.containsKey(rechercher)) {
            System.out.println("\nNote de " + rechercher + " : "
                    + etudientnote.get(rechercher));
        } else {
            System.out.println("Etudiant: "+rechercher+" introuvable!!");
        }
     
        etudientnote.put("Maryam", 12.0); 
        System.out.println("\nNote d'maryam modifiée : " + etudientnote.get("Maryam"));
    
        etudientnote.remove("YAHYA Ibn Main");
        System.out.println("\nAprès suppression :");
        for (String nom : etudientnote.keySet()) {
            System.out.println(nom + " : " + etudientnote.get(nom));
        }

        
        double somme = 0;
        for (double note : etudientnote.values()) {
            somme += note;
        }
        double moyenne = somme / etudientnote.size();

        System.out.println("\nMoyenne générale : " + moyenne);
    }
        
        
        
  
		
	}

