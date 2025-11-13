package fr.fms.entities;

public class Capital {

	public String city;
	public String country;
	public int population;
	public String monument;
	
	// constructeur 
	public Capital (String city, String country, int population, String monument ) {
		this.city = city;
		this.country = country;
		this.population = population;
		this.monument = monument;
	}
	
	// Accesseurs getter et setter
	
	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public String getMonument() {
		return monument;
	}

	public void setMonument(String monument) {
		this.monument = monument;
	}

	public String toString() {
		return this.city + ", " + this.country + ", "+ this.population + " d'habitants, monument : " + this.monument;
	}


	

}
