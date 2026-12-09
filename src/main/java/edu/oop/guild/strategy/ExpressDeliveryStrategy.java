package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
	// Estimates coins from request
	@Override
	public int estimateCoins(DeliveryRequest request) {
		// Checks if request is null
		if (request == null) {
			throw new NullPointerException();
		}
		
		// Calculation for coins
		int coins = 25 +  2 * request.getWeightKg()
			+ 4 * request.getDistanceLeagues();
		
		// Extra coins if fragile package
		if (request.isFragile()) {
			coins += 10;
		}
		
		return coins;
	}
}
