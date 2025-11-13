package fr.fms.entities;


public class Commerciale {
	public Person person;
	public double CA;
	
	public Commerciale(Person person, double CA ) {
		this.person = person;	
		this.CA = CA;
		
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	public double getSalary() {
		return CA;
	}

	public void setSalary(double CA) {
		if (CA < 1) {
			System.out.println("Salaire ne peut pas être négatif ou nul");
			this.CA = 0.01;
		}else {
			this.CA = CA;
		}

	}
	
	public String toString() {
		//We only return the ones with Paris in address or when born in france

		return "Commerciale : " + person + " % CA : "+ CA;
				

	}
	

}
