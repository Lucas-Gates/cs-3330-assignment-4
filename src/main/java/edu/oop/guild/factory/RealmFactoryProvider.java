package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {
    //returns the right realm factory for the tyoe
    public RealmFactory forRealm(RealmType realmType) {
        if (realmType == null) {
            throw new NullPointerException("You can't have a null realm type");
        }
        if (realmType == RealmType.SKY) {
            return new SkyRealmFactory();
        }
        return new UndergroundRealmFactory();
    }
}