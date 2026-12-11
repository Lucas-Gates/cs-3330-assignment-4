package edu.oop.guild.factory;

import edu.oop.guild.creature.CloudDragon;
import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.SkyRibbonSeal;

public class SkyRealmFactory implements RealmFactory {
    //returns a CloudDragon courier
    @Override
    public Creature createCourier() {
        return new CloudDragon();
    }
    //returns a SkyRibbonSeal
    @Override
    public PackageSeal createSeal() {
        return new SkyRibbonSeal();
    }
}