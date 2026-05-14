package Partie1_ArrayList;

public class Etudiant {
    private int id;
    private String nom;
    private double moyenne;

   
    public Etudiant(int id, String nom, double moyenne) {
        this.id = id;
        this.moyenne = moyenne;
        this.nom = nom;
  
    }
    public int getId() { 
    	return id;
    }
    public String getNom() { 
    	return nom; 
    }
    public double getMoyenne() {
    	return moyenne;
    }

    public void setNom(String nom) { 
    	this.nom = nom; 
    }
    public void setMoyenne(double moyenne) { 
    	this.moyenne = moyenne; 
    }
    
    public String toString() {
        return "Etudiant [id=" + id + ", nom=" + nom + ", moyenne=" + moyenne + "]";
    }
	

		

		
		
	

}
