package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.creature.TunnelMole;
import edu.oop.guild.seal.GlowStoneSeal;
import edu.oop.guild.seal.PackageSeal;

public class UndergroundRealmFactory implements RealmFactory {
    //returns a TunnelMole courier
    @Override
    public Creature createCourier() {
        return new TunnelMole();
    }
    //returns a GlowStoneSeal
    @Override
    public PackageSeal createSeal() {
        return new GlowStoneSeal();
    }
}