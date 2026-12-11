package edu.oop.guild.model;


public enum PackageType {
	//initializing enum constants
	//changing to match the test constraints

	FOOD("Snack crate"), POTION("Potion case"),ARTIFACT("Ancient artifact");
	private final String label; 
	
	//adding constructors 
	PackageType (String label) {
		this.label = label;
	}
	public String label() {
		return label;
	}

	

}
