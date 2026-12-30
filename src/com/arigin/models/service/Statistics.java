package com.arigin.models.service;

import com.arigin.models.Island;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.service.util.EntityView;

import java.util.Map;
import java.util.stream.Collectors;

public class Statistics implements PrintAnimalToColsole, Runnable {
    private final Island island;

    public Statistics(Island island) {
        this.island = island;
    }

    private synchronized Map<Class<?>, Long> calculateStatistics() {
        return island.getIsland().values().stream()
                .filter(e -> e != null)
                .filter(e -> e.getWeight() != null && e.getWeight() > 0)
                .collect(Collectors.groupingBy(Entity::getClass, Collectors.counting()));
    }

    @Override
    public synchronized void printToConsole() {
        calculateStatistics().forEach((clazz, count) ->
                System.out.println(clazz.getSimpleName()
                        + " : " + EntityView.view(clazz)
                        + " quantity = " + count));
        System.out.println();
    }

    @Override
    public void run() {
        printToConsole();
    }
}