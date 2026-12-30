package com.arigin.models.plants;

import com.arigin.models.abstracts.Animal;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.predators.Predator;

public abstract class Plant extends Animal {
    protected Plant(Entity entity) { super(entity); }
    public Plant() { super(); }
}
