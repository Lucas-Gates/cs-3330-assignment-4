package edu.oop.guild.model;


public enum PackageType {
	//initializing enum constants
	FOOD("Food"), POTION("potion"),ARTIFACT("artifact)");
	private final String label; 
	
	//adding constructors 
	PackageType (String label) {
		this.label = label;
	}
	public String label() {
		return label;
	}

	

}
