package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

public interface RealmFactory {
    //makes courier creature and package seal 
    Creature createCourier();
    PackageSeal createSeal();
}