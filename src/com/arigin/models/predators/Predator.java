package com.arigin.models.predators;

import com.arigin.models.abstracts.Animal;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.plants.Plants;

public abstract class Predator extends Animal {
    protected Predator(Entity entity) { super(entity); }
    public Predator() { super(); }
}

