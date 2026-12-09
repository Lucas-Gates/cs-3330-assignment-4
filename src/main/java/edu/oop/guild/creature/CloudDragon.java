package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

public class CloudDragon implements Creature {
	// Gets creature name
	@Override
	public String name() {
		return "Nimbus the Cloud Dragon";
	}

	// Gets creature carrying capacity
	@Override
	public int carryingCapacityKg() {
		return 80;
	}

	// Gets creature native realm
	@Override
	public RealmType nativeRealm() {
		return RealmType.SKY;
	}
}
