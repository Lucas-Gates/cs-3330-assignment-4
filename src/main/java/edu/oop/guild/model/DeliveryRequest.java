package edu.oop.guild.model;

public class DeliveryRequest {
	//initializing variable fields
	private final PackageType packageType;
	private final int weightKg;
	private final int distanceLeagues;
	private final RealmType destinationRealm;
	private final boolean fragile;
	
	//basic constructor
	// added null checks
	public DeliveryRequest(PackageType packageType,int weightKg, 
			int distanceLeagues,RealmType destinationRealm,boolean fragile) {
		if (packageType == null || destinationRealm == null ) {
            throw new NullPointerException();
        }
        if (weightKg <= 0 || distanceLeagues <= 0) {
            throw new IllegalArgumentException();
        }
		this.packageType =  packageType;
		this.weightKg = weightKg;
		this.distanceLeagues = distanceLeagues;
		this.destinationRealm = destinationRealm;
		this.fragile = fragile;
		
	}
	
	
	//getters
	public PackageType getPackageType() {
		return this.packageType;
	}
	
	public int getWeightKg() {
		return this.weightKg;
	}
	
	public int getDistanceLeagues() {
		return this.distanceLeagues;
	}
	
	public RealmType getDestinationRealm() {
		return this.destinationRealm;
	}
	
	public boolean isFragile() {
		return this.fragile;
	}
	
	
};