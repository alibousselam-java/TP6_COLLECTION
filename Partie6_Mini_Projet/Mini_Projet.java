package Partie6_Mini_Projet;

public class Mini_Projet {
	private String ISBN;
	private String Titre ;
	private String Auteur ;
	private int Année  ;
	 public  Mini_Projet(String ISBN,String Titre, String Auteur, int Année) {
		 this.ISBN=ISBN;
		 this.Titre=Titre;
		 this.Auteur=Auteur;
		 this.Année=Année;
	 }
	 public String  getISBN () {
		 return ISBN;		 
	 }
	 public String getTitre() {
		 return Titre;		 
	 }
	 public String getAuteur() {
		 return Auteur;		 
	 }
	 public int getAnnée () {
		 return Année;		 
	 }
	 public String toString() {
	        return "Livre [ISBN=" + ISBN + ", Titre :" + Titre + ", Auteur: " + Auteur + ", Année: " + Année + "]";
	    }
	 
	 

}
