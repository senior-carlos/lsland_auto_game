package com.arigin.models.service;

import com.arigin.models.Island;

public class AnyTimeLater {
    private final Island island;
    private final Runnable changeProperties;
    private final Runnable action;
    private final Runnable print;
    private final Runnable statistics;
    private final int days;

    public AnyTimeLater(Island island,
                        Runnable changeProperties,
                        Runnable action,
                        Runnable print,
                        Runnable statistics,
                        int days) {
        this.island = island;
        this.changeProperties = changeProperties;
        this.action = action;
        this.print = print;
        this.statistics = statistics;
        this.days = days;
    }

    public void swichOnGame() throws InterruptedException {
        for (int day = 0; day < days && !island.isNullMap(); day++) {
            changeProperties.run();
            action.run();
            print.run();
            statistics.run();
            Thread.sleep(200);
        }
    }
}