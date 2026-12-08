package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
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

	// Checks whether creature can carry the request
	@Override
	public boolean canCarry(DeliveryRequest request) {
		return request.getDestinationRealm() == nativeRealm()
			&& request.getWeightKg() <= carryingCapacityKg();
	}
}
