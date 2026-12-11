package edu.oop.guild.model;

public enum RealmType {
	//initializing enum constants
	//changing to match the test constraints
	SKY("Sky Kingdom"), UNDERGROUND("Underground Market");
	private final String displayName;
	
	//adding constructors 
	RealmType(String DisplayName){
		this.displayName = DisplayName;
	}
	public String displayName() {
		return displayName;
	}
	

}
