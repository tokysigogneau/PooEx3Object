package fr.fms.entities;

public class EmployeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee pierre = new Employee (new Person ("Luckard", "Pierre", 26, "15 rue de la richesse", 
						  new City ("Tokyo", "Japon", 2100000)), 15222);
		
		
		System.out.println(pierre);

	}

}
