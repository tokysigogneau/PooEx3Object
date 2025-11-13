package fr.fms.entities;


public class Employee {
	public Person person;
	public double salary;
	
	public Employee(Person person, double salary ) {
		this.person = person;
		this.salary = salary;
		
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if (salary < 1) {
			System.out.println("Salaire ne peut pas être négatif ou nul");
			this.salary = 1;
		}else {
			this.salary = salary;
		}

	}
	
	public String toString() {
		//We only return the ones with Paris in address or when born in france

		return  "Employee " + person + " Salaire : "+ salary +"€ ";
				

	}
	

}
