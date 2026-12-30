package com.arigin.models.enums;

import com.arigin.models.abstracts.Entity;
import com.arigin.models.herbivores.*;
import com.arigin.models.plants.Plants;
import com.arigin.models.predators.*;

public enum EntityType {
    WOLF("Wolf", Wolf.class),
    FOX("Fox", Fox.class),
    BEAR("Bear", Bear.class),
    EAGLE("Eagle", Eagle.class),
    BOA_CONSTRICTOR("BoaConstrictor", BoaConstrictor.class),
    HORSE("Horse", Horse.class),
    DEER("Deer", Deer.class),
    RABBIT("Rabbit", Rabbit.class),
    MOUSE("Mouse", Mouse.class),
    GOAT("Goat", Goat.class),
    SHEEP("Sheep", Sheep.class),
    WILD_BOAR("WildBoar", WildBoar.class),
    BUFFALO("Buffalo", Buffalo.class),
    DUCK("Duck", Duck.class),
    CATERPILLAR("Caterpillar", Caterpillar.class),
    PLANTS("Plants", Plants.class);

    private final String type;
    private final Class<? extends Entity> clazz;

    EntityType(String type, Class<? extends Entity> clazz) {
        this.type = type;
        this.clazz = clazz;
    }

    public String getType() { return type; }
    public Class<? extends Entity> getClazz() { return clazz; }
}