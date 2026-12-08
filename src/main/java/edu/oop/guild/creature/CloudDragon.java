package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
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

	// Checks whether creature can carry the request
	@Override
	public boolean canCarry(DeliveryRequest request) {
		 return request.getDestinationRealm() == nativeRealm()
			 && request.getWeightKg() <= carryingCapacityKg();
	}
}
