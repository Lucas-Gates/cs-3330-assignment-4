package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

public interface Creature {
	// Required information
	String name();
	int carryingCapacityKg();
	RealmType nativeRealm();
	
	// Same for both creatures
	default boolean canCarry(DeliveryRequest request) {
		// Checks if request
		if (request == null) {
			throw new NullPointerException();
		}
				
		return request.getDestinationRealm() == nativeRealm()
			&& request.getWeightKg() <= carryingCapacityKg();
	}
}
