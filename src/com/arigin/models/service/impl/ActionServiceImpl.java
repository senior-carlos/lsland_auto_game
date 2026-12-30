package com.arigin.models.service.impl;

import com.arigin.config.FieldSizeConfig;
import com.arigin.config.PossibilityOfEatingConfig;
import com.arigin.models.Island;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.enums.DirectionType;
import com.arigin.models.island.Field;
import com.arigin.models.plants.Plant;
import com.arigin.models.service.EatService;
import com.arigin.models.service.MoveService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ActionServiceImpl implements MoveService, EatService, Runnable {
    private final Island island;
    private final Random random;
    private final FieldSizeConfig fieldSizeConfig;
    private final PossibilityOfEatingConfig possibilityOfEatingConfig;

    public ActionServiceImpl(Island island, FieldSizeConfig fieldSizeConfig,
                             PossibilityOfEatingConfig possibilityOfEatingConfig, Random random) {
        this.island = island;
        this.fieldSizeConfig = fieldSizeConfig;
        this.possibilityOfEatingConfig = possibilityOfEatingConfig;
        this.random = random;
    }

    @Override
    public synchronized void move(Random random) {
        int width = fieldSizeConfig.getWidth();
        int height = fieldSizeConfig.getHeight();

        Entity[][] snapshot = new Entity[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                snapshot[x][y] = island.getElementFromArraysOfEntities(x, y);
            }
        }

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Entity entity = snapshot[x][y];
                if (entity == null || entity instanceof Plant) {
                    continue;
                }
                int velocity = entity.getVelocity() == null ? 0 : entity.getVelocity();
                int curX = x;
                int curY = y;
                for (int step = 0; step < velocity; step++) {
                    DirectionType dir = DirectionType.values()[
                            random.nextInt(DirectionType.values().length)];
                    int nextX = curX + dir.getMoveX();
                    int nextY = curY + dir.getMoveY();
                    if (nextX < 0 || nextX >= width || nextY < 0 || nextY >= height) {
                        continue;
                    }
                    if (island.getElementFromArraysOfEntities(nextX, nextY) == null) {
                        island.setArraysOfEntities(entity, nextX, nextY);
                        island.setIsland(new Field(nextX, nextY), entity);
                        island.setArraysOfEntities(null, curX, curY);
                        island.getIsland().remove(new Field(curX, curY));
                        curX = nextX;
                        curY = nextY;
                    }
                }
            }
        }
    }

    @Override
    public synchronized void eat(Map<Map<Entity, Entity>, Integer> eatOrNo) {
        int width = fieldSizeConfig.getWidth();
        int height = fieldSizeConfig.getHeight();

        Entity[][] snapshot = new Entity[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                snapshot[x][y] = island.getElementFromArraysOfEntities(x, y);
            }
        }

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Entity eater = snapshot[x][y];
                if (eater == null || eater instanceof Plant) {
                    continue;
                }
                if (eater.getWeight() == null || eater.getWeight() <= 0) {
                    continue;
                }
                List<Field> neighbours = neighbours(x, y, width, height);
                if (neighbours.isEmpty()) {
                    continue;
                }
                Field target = neighbours.get(ThreadLocalRandom.current().nextInt(neighbours.size()));
                Entity prey = snapshot[target.getX()][target.getY()];
                if (prey == null || prey.getWeight() == null || prey.getWeight() <= 0) {
                    continue;
                }
                Integer percent = findPercent(eater, prey, eatOrNo);
                if (percent == null || ThreadLocalRandom.current().nextInt(100) >= percent) {
                    continue;
                }
                double etalon = eater.getWeight();
                double newWeight = Math.min(etalon, eater.getWeight() + prey.getWeight());
                eater.setWeight(newWeight);
                prey.setWeight(0.0);
                island.setArraysOfEntities(null, target.getX(), target.getY());
                island.getIsland().remove(target);
            }
        }
    }

    private Integer findPercent(Entity eater, Entity prey, Map<Map<Entity, Entity>, Integer> eatOrNo) {
        for (Map.Entry<Map<Entity, Entity>, Integer> entry : eatOrNo.entrySet()) {
            for (Map.Entry<Entity, Entity> e : entry.getKey().entrySet()) {
                if (e.getKey().getClass().equals(eater.getClass())
                        && e.getValue().getClass().equals(prey.getClass())) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }

    private List<Field> neighbours(int x, int y, int width, int height) {
        List<Field> result = new ArrayList<>(4);
        if (x > 0) result.add(new Field(x - 1, y));
        if (x < width - 1) result.add(new Field(x + 1, y));
        if (y > 0) result.add(new Field(x, y - 1));
        if (y < height - 1) result.add(new Field(x, y + 1));
        return result;
    }

    @Override
    public void run() {
        move(random);
        sleep();
        eat(possibilityOfEatingConfig.getPossibilityOfEating());
        sleep();
    }

    private static void sleep() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}