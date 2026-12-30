package com.arigin.models.abstracts;


import com.arigin.models.herbivores.*;
import com.arigin.models.plants.Plants;
import com.arigin.models.predators.*;

public abstract class Animal extends Entity {
    protected Animal(Double weight, Integer maxCountOfMovesOnField, Integer velocity, Double eatToFull) {
        super(weight, maxCountOfMovesOnField, velocity, eatToFull);
    }
    protected Animal(Entity other) { super(other); }
    public Animal() { super(); }
}
