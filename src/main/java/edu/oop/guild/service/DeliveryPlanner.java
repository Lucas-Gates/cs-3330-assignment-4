package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

public class DeliveryPlanner {
    private final RealmFactory factory;
    private final DeliveryCostStrategy costStrategy;
    private final GuildLog log;

    //stores the factory, cost strategy and guild log
    public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy costStrategy, GuildLog log) {
        if (factory == null || costStrategy == null || log == null) {
            throw new NullPointerException("You can't have a null factory, costStrategy or log");
        }
        this.factory = factory;
        this.costStrategy = costStrategy;
        this.log = log;
    }
    
    //builds, logs and returns a DeliveryPlan
    public DeliveryPlan plan(DeliveryRequest request) {
        if (request == null) {
            throw new NullPointerException("You can't have a null request");
        }
        Creature courier = factory.createCourier();
        if (!courier.canCarry(request)) {
            throw new IllegalStateException("The package cannot be carried by the courier");
        }
        PackageSeal seal = factory.createSeal();
        String baseLabel = request.getPackageType().label() + " to " + request.getDestinationRealm().displayName();
        String sealedLabel = seal.apply(baseLabel);
        int priceInCoins = costStrategy.estimateCoins(request);
        DeliveryPlan deliveryPlan = new DeliveryPlan(request, courier, sealedLabel, priceInCoins);
        log.record(deliveryPlan.summary());
        return deliveryPlan;
    }
}