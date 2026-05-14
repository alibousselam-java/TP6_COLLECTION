package Partie2_LinkedList;

public class Client {
	private int numero ;
	private String nom ; 
	public Client (int numero, String nom ) {
		 this.nom=nom;
		 this.numero=numero ;
		 
	 }
	public int getNumero () {
		return numero ; 
	}
	public void setNumero () {
		this.numero =numero ; 
	}
	public String  getNom () {
		return nom ; 
	}
	public void setNom () {
		this.nom =nom ; 
	}
	public String toString() {
        return "Client [numéro=" + numero + ", nom=" + nom + "]";
	}
	
}
