package com.arigin.models.service;

import com.arigin.models.Island;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.herbivores.*;
import com.arigin.models.plants.Plants;
import com.arigin.models.predators.*;

public class ChangePropertiesOfEntityInTheEndOfDay implements Runnable {
    private final Island island;

    public ChangePropertiesOfEntityInTheEndOfDay(Island island) {
        this.island = island;
    }

    public synchronized void changePropertiesOfEntityAfterDay() {
        island.getIsland().values().forEach(this::reduceWeight);
        island.getIsland().entrySet().removeIf(e -> {
            Entity v = e.getValue();
            boolean dead = v != null && v.getWeight() != null && v.getWeight() <= 0;
            if (dead) {
                island.setArraysOfEntities(null, e.getKey().getX(), e.getKey().getY());
            }
            return dead;
        });
    }

    private void reduceWeight(Entity entity) {
        if (entity == null || entity.getWeight() == null) {
            return;
        }
        entity.setWeight(entity.getWeight() - metabolism(entity));
    }

    private double metabolism(Entity entity) {
        if (entity instanceof Bear) return 50;
        if (entity instanceof BoaConstrictor) return 1;
        if (entity instanceof Fox) return 0.5;
        if (entity instanceof Eagle) return 0.5;
        if (entity instanceof Wolf) return 5;
        if (entity instanceof Horse) return 50;
        if (entity instanceof Deer) return 40;
        if (entity instanceof Rabbit) return 0.1;
        if (entity instanceof Mouse) return 0.001;
        if (entity instanceof Goat) return 4;
        if (entity instanceof Sheep) return 5;
        if (entity instanceof WildBoar) return 40;
        if (entity instanceof Buffalo) return 70;
        if (entity instanceof Duck) return 0.1;
        if (entity instanceof Caterpillar) return 0.001;
        if (entity instanceof Plants) return 0.01;
        return 0;
    }

    @Override
    public void run() {
        changePropertiesOfEntityAfterDay();
    }
}