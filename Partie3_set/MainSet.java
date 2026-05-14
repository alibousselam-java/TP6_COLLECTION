package Partie3_set;
import java.util.HashSet;
import java.util.TreeSet;

public class MainSet {

	public static void main(String[] args) {
		HashSet<String> Matieres =new HashSet<>();
		
		Matieres.add("Mathematiques");
		Matieres.add("pysique");
		Matieres.add("Informatique");
		Matieres.add("Arabic");
		Matieres.add("pysique");

		System.out.println(Matieres.size());
		
		System.out.println("\nListe des matières (HashSet) :");
        for (String m : Matieres) {
            System.out.println(m);
        }
        
        TreeSet<String> matieresTriees = new TreeSet<>(Matieres);
        System.out.println("\nListe des matières triées (TreeSet) :");
        for (String m : matieresTriees) {
            System.out.println(m);
        }
        

	}

}
