package com.arigin.models.service.impl;

import com.arigin.models.Island;
import com.arigin.models.abstracts.Entity;
import com.arigin.models.island.Field;
import com.arigin.models.service.PrintAnimalToColsole;
import com.arigin.models.service.util.EntityView;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

public class PrintAnimalToColsoleImp implements PrintAnimalToColsole, Runnable {
    private final Island island;

    public PrintAnimalToColsoleImp(Island island) {
        this.island = island;
    }

    @Override
    public synchronized void printToConsole() {
        orderingHashMap();
        changeArray();

        for (int i = 0; i < island.getArraysOfEntities().length; i++) {
            for (int i1 = 0; i1 < island.getArraysOfEntities()[i].length; i1++) {
                System.out.print(EntityView.view(island.getArraysOfEntities()[i][i1]) + "\t");
            }
            System.out.println();
        }
    }

    private void orderingHashMap() {
        island.getIsland().entrySet().stream()
                .sorted(Comparator.comparing((x) -> x.getKey().getY()))
                .sorted(Comparator.comparing((x) -> x.getKey().getX()))
                .collect(LinkedHashMap::new,
                        (m, c) -> m.put(c.getKey(), c.getValue()),
                        LinkedHashMap::putAll);
    }

    private void changeArray() {
        for (Map.Entry<Field, Entity> fieldEntityEntry : island.getIsland().entrySet()) {
            island.setArraysOfEntities(fieldEntityEntry.getValue(),
                    fieldEntityEntry.getKey().getX(),
                    fieldEntityEntry.getKey().getY());
        }
    }

    @Override
    public void run() {
        printToConsole();
    }
}