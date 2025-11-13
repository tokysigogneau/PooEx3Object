package fr.fms.entities;

public class TestEx3 {
	public static void main (String[] args) {
		Capital paris = new Capital ("Paris", "France", 2000000, "Tour Eifel");
		Capital london = new Capital ("Londres", "GB", 9400000, "Bigben");
		
		System.out.println(paris);
		System.out.println(london);
	}

}
