package Partie5_TreeMap;
import java.util.*;

public class TreeMap_Main {
	public static void main(String[] args) {
		TreeMap<Integer, String> ed = new TreeMap<>();
		
		ed.put(1,"ali");
		ed.put(2,"alii");
		ed.put(3,"aliii");
		ed.put(4,"aliiii");
		ed.put(5,"aliiiii");
		
		System.out.println("\nlist des etudient :");
		for (Integer key  : ed.keySet()) {
            System.out.println(key+ ":" +ed.get(key));
        }
		
		
        System.out.println("\nPremier étudiant :");
        System.out.println(ed.firstKey() + " : "+ ed.get(ed.firstKey()));

        System.out.println("\nDernier étudiant :");
        System.out.println(ed.lastKey() + " : "+ ed.get(ed.lastKey()));

        
        System.out.println("\nEtudiants avec numéro > 100 :");

        for (Integer num : ed.tailMap(101).keySet()) {
            System.out.println(num + " : "+ ed.get(num));
        }
    }
		
		
		
		
		
		
		
}

