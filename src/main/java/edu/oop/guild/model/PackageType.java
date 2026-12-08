package edu.oop.guild.model;


public enum PackageType {
	FOOD("Food"), POTION("potion"),ARTIFACT("artifact)");
	private final String label; 
	
	PackageType (String label) {
		this.label = label;
	}
	public String label() {
		return label;
	}

	

}
