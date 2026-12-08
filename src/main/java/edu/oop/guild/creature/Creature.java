package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

public interface Creature {
	String name();
	int carryingCapacityKg();
	RealmType nativeRealm();
	boolean canCarry(DeliveryRequest request);
}
