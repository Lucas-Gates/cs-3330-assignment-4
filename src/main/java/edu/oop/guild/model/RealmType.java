package edu.oop.guild.model;

public enum RealmType {
	SKY("sky"), UNDERGROUND("underground");
	private final String displayName;
	
	RealmType(String DisplayName){
		this.displayName = DisplayName;
	}
	public String displayName() {
		return displayName;
	}
	

}
