package Partie6_Mini_Projet;
import java.util.*;

public class Main_Mini_Projet {
	public static void main(String[] args) {
		ArrayList<Mini_Projet> livre = new ArrayList<>();
		
		livre.add(new Mini_Projet("ISBN1","java","ahmed",4));
		livre.add(new Mini_Projet("ISBN2","python","akram",9));
		livre.add(new Mini_Projet("ISBN3","c++","yassine",8));
		livre.add(new Mini_Projet("ISBN4","django","walid",5));
		
		HashSet<String> categories =new HashSet<>();
		
		categories.add("Informatique");
        categories.add("Mathématiques");
        categories.add("Informatique");
        
        
        HashMap<String, Mini_Projet> emprunts = new HashMap<>();
        
        emprunts.put("Etudiant1", livre.get(0));  
        emprunts.put("Etudiant3", livre.get(2));    
        
        String LIVRE_CHERCHER="java" ;
        for(Mini_Projet l : livre) {
        	if(l.getTitre().equalsIgnoreCase(LIVRE_CHERCHER)) {
        		System.out.println("\nLivre trouvé : " + l);	
        	}
        }
        
        String suprimer= "ISBN3";
        livre.removeIf(l -> l.getISBN().equals(suprimer));
        
		System.out.println("\n list des Livres disponibles apres supprission: ");	
		for ( Mini_Projet livr : livre ) {
    		System.out.println(livr);	
		}
	
	}
	
}
