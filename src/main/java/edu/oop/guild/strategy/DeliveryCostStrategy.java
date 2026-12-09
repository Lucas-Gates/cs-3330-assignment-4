package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public interface DeliveryCostStrategy {
	// Required information
	int estimateCoins(DeliveryRequest request);
}
