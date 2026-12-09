package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

public class TunnelMole implements Creature {
	// Gets creature name
	@Override
	public String name() {
		return "Grumble the Tunnel Mole";
	}

	// Gets creature carrying capacity
	@Override
	public int carryingCapacityKg() {
		return 30;
	}

	// Gets creature native realm
	@Override
	public RealmType nativeRealm() {
		return RealmType.UNDERGROUND;
	}
}
