package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
	// Estimates coins from request
	@Override
	public int estimateCoins(DeliveryRequest request) {
		// Checks if request is null
		if (request == null) {
			throw new NullPointerException();
		}
		
		// Calculation for coins
		int coins = 20 + 2 * request.getDistanceLeagues()
			+ 2 * request.getWeightKg();
		
		// Extra coins if potion or artifact
		if (request.getPackageType() == PackageType.POTION) {
			coins += 5;
		} else if (request.getPackageType() == PackageType.ARTIFACT) {
			coins += 17;
		}
		
		return coins;
	}
}
