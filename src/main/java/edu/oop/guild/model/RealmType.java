package edu.oop.guild.model;

public enum RealmType {
	//initializing enum constants
	SKY("sky"), UNDERGROUND("underground");
	private final String displayName;
	
	//adding constructors 
	RealmType(String DisplayName){
		this.displayName = DisplayName;
	}
	public String displayName() {
		return displayName;
	}
	

}
