
package Partie2_LinkedList;
import java.util.LinkedList;
class mainClient {
	public static void main(String[] args) {
	LinkedList<Client> clients=new LinkedList<>();
	
	clients.add(new Client(2,"Ali"));
	clients.add(new Client(3,"MOHAMED"));
	clients.add(new Client(4,"Omar"));
	clients.add(new Client(5,"Othman"));
	
	System.out.println("list d'attente  des clients :");
	for(Client c : clients ) {
		System.out.println(c);
	}
	Client premier=clients.poll();
	System.out.println("premier " +premier);

	clients.add(new Client(1,"karim"));
	
	Client dernier = clients.peek();
	System.out.println("dernier " +dernier);
	
	
	

}}
