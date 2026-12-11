package edu.oop.guild.model;
import edu.oop.guild.creature.Creature;

public class DeliveryPlan {
	//initializing varibles
	//private final PackageType packageType;
	private final DeliveryRequest request;
	private final Creature courier;
	private final String sealedLabel;
	private final int priceInCoins;
	
	//basic constructors 
	// adding null pointer exceptions and illegal arg 
	public DeliveryPlan(DeliveryRequest request,Creature courier,
			String sealedLabel,int priceInCoins){
		if (request == null || courier == null || sealedLabel == null) {
            throw new NullPointerException();
        }
        if (sealedLabel.isBlank() || priceInCoins < 0) {
            throw new IllegalArgumentException();
        }
		this.request = request;
		this.courier = courier;
		this.sealedLabel = sealedLabel;
		this.priceInCoins = priceInCoins;
		
	}
	
	//getter methods
	public DeliveryRequest getRequest() {
		return this.request;
	}
	public Creature getCourier() {
		return this.courier;
	}
	public String getSealedLabel() {
		return this.sealedLabel;
	}
	public int getPriceInCoins() {
		return this.priceInCoins;
	}
	// adding the summary field 
	public String summary() {
		return courier.name() + " delivers " + sealedLabel + " for " + priceInCoins + " coins";
    }

}