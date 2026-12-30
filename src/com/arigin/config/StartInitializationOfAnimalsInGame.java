package com.arigin.config;

import com.arigin.models.abstracts.Entity;
import com.arigin.models.enums.EntityType;
import com.arigin.models.herbivores.Herbivore;
import com.arigin.models.plants.Plant;
import com.arigin.models.predators.Predator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class StartInitializationOfAnimalsInGame {

    private enum Kind { PREDATOR, HERBIVORE, PLANT }

    private final List<Entity> startListOfHerbivores;
    private final List<Entity> startListOfPredators;
    private final List<Entity> startListOfPlants;
    private final List<Entity> allEntities;

    public StartInitializationOfAnimalsInGame(Random random,
                                              FieldSizeConfig fieldSizeConfig,
                                              EntityCharacteristicsConfig entityCharacteristicsConfig) {
        this.startListOfHerbivores = generate(random, entityCharacteristicsConfig,
                fieldSizeConfig.getMaxStartQualityOfHerbivores(), Kind.HERBIVORE);
        this.startListOfPredators = generate(random, entityCharacteristicsConfig,
                fieldSizeConfig.getMaxStartQualityOfPredators(), Kind.PREDATOR);
        this.startListOfPlants = generate(random, entityCharacteristicsConfig,
                fieldSizeConfig.getMaxQualityOfPlant(), Kind.PLANT);

        List<Entity> all = new ArrayList<>();
        all.addAll(startListOfPredators);
        all.addAll(startListOfPlants);
        all.addAll(startListOfHerbivores);
        this.allEntities = all;
    }

    public List<Entity> getStartListOfHerbivors() { return startListOfHerbivores; }
    public List<Entity> getStartListOfPredator() { return startListOfPredators; }
    public List<Entity> getStartListOfPlants() { return startListOfPlants; }
    public List<Entity> getAllEntities() { return allEntities; }

    private List<Entity> generate(Random random,
                                  EntityCharacteristicsConfig config,
                                  int quality,
                                  Kind kind) {
        List<Entity> prototypes = new ArrayList<>();
        for (Map.Entry<EntityType, Entity> e : config.getEntityMapConfig().entrySet()) {
            Entity entity = e.getValue();
            boolean matches = switch (kind) {
                case PREDATOR -> entity instanceof Predator;
                case HERBIVORE -> entity instanceof Herbivore;
                case PLANT -> entity instanceof Plant;
            };
            if (matches) {
                prototypes.add(entity);
            }
        }
        if (prototypes.isEmpty()) {
            throw new IllegalStateException("No prototypes for kind " + kind);
        }
        List<Entity> result = new ArrayList<>(quality);
        for (int i = 0; i < quality; i++) {
            result.add(prototypes.get(random.nextInt(prototypes.size())));
        }
        return result;
    }
}