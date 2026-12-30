package com.arigin.models;

import com.arigin.config.FieldSizeConfig;
import com.arigin.config.StartInitializationOfAnimalsInGame;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.island.Field;
import com.arigin.models.service.PrintAnimalToColsole;
import com.arigin.models.service.util.EntityView;

import java.util.*;

public class Island implements PrintAnimalToColsole {
    private volatile Entity[][] arraysOfEntities;
    private volatile Map<Field, Entity> island = new LinkedHashMap<>();

    public Island(StartInitializationOfAnimalsInGame init, Random random, FieldSizeConfig config) {
        int w = config.getWidth();
        int h = config.getHeight();
        this.arraysOfEntities = new Entity[w][h];
        this.island = startToFillIsland(init, random, w, h);
    }

    public Entity[][] getArraysOfEntities() {
        return arraysOfEntities;
    }

    // ВАЖНО: параметры x, y — первый x, второй y
    public void setArraysOfEntities(Entity entity, int x, int y) {
        this.arraysOfEntities[x][y] = entity;
    }

    // ВАЖНО: параметры x, y — первый x, второй y
    public Entity getElementFromArraysOfEntities(int x, int y) {
        return this.arraysOfEntities[x][y];
    }

    public void setIsland(Field field, Entity entity) {
        if (entity == null) {
            this.island.remove(field);
        } else {
            this.island.put(field, entity);
        }
    }

    public void setIsland(Map<Field, Entity> island) {
        this.island = island;
    }

    public Map<Field, Entity> getIsland() {
        return island;
    }

    public Entity getEntity(Field field) {
        return island.get(field);
    }

    public synchronized boolean isNullMap() {
        return island.values().stream().noneMatch(Objects::nonNull);
    }

    private Map<Field, Entity> startToFillIsland(StartInitializationOfAnimalsInGame init,
                                                 Random random, int w, int h) {
        List<Entity> all = new ArrayList<>(init.getAllEntities());
        while (all.size() < w * h) {
            all.add(null);
        }
        Collections.shuffle(all, random);

        Map<Field, Entity> map = new LinkedHashMap<>(w * h);
        int k = 0;
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                Field field = new Field(x, y);
                Entity entity = all.get(k++);
                map.put(field, entity);
                arraysOfEntities[x][y] = entity;
            }
        }
        return map;
    }

    @Override
    public void printToConsole() {
        for (Entity[] row : arraysOfEntities) {
            for (Entity e : row) {
                System.out.print(EntityView.view(e) + "\t");
            }
            System.out.println();
        }
    }
}