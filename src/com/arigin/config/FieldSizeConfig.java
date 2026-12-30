package com.arigin.config;

import com.arigin.constants.Constants;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class FieldSizeConfig {
    private final int width;
    private final int height;
    private final int daysOfLine;
    private final int maxStartQualityOfPredators;
    private final int maxStartQualityOfHerbivores;
    private final int maxStartQualityOfPlants;
    private final int maxQualityOfEntity;

    public FieldSizeConfig() {
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(Path.of(Constants.SETTINGS_PROPERTIES))) {
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Cannot read " + Constants.SETTINGS_PROPERTIES, e);
        }
        this.width = intProp(props, "wight");
        this.height = intProp(props, "hight");
        this.daysOfLine = intProp(props, "daysOfLine");
        this.maxStartQualityOfPredators = intProp(props, "maxStartQualityOfPredators");
        this.maxStartQualityOfHerbivores = intProp(props, "maxStartQualityOfHerbivores");
        this.maxStartQualityOfPlants = intProp(props, "maxStartQualityOfPlants");
        this.maxQualityOfEntity = intProp(props, "maxQualityOfEntity");
    }

    private static int intProp(Properties props, String key) {
        String value = props.getProperty("island." + key);
        if (value == null) {
            value = props.getProperty(key);
        }
        if (value == null) {
            throw new IllegalStateException("Missing property: " + key
                    + " (also tried island." + key + ")");
        }
        return Integer.parseInt(value.trim());
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getDaysOfLine() { return daysOfLine; }
    public int getMaxStartQualityOfPredators() { return maxStartQualityOfPredators; }
    public int getMaxStartQualityOfHerbivores() { return maxStartQualityOfHerbivores; }
    public int getMaxQualityOfPlant() { return maxStartQualityOfPlants; }
    public int getMaxQualityOfEntity() { return maxQualityOfEntity; }
}