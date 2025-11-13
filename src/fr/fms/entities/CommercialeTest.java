package fr.fms.entities;

public class CommercialeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Commerciale jean = new Commerciale (new Person ("Potato", "Jean", 39, "17 rue de la destinée", 
						  new City ("Bordeaux", "France", 230000)), 3);
		
		
		System.out.println(jean);

	}

}
