package com.arigin;

import com.arigin.config.EntityCharacteristicsConfig;
import com.arigin.config.FieldSizeConfig;
import com.arigin.config.PossibilityOfEatingConfig;
import com.arigin.config.StartInitializationOfAnimalsInGame;
import com.arigin.constants.Constants;
import com.arigin.models.Island;
import com.arigin.models.service.AnyTimeLater;
import com.arigin.models.service.ChangePropertiesOfEntityInTheEndOfDay;
import com.arigin.models.service.Statistics;
import com.arigin.models.service.impl.ActionServiceImpl;
import com.arigin.models.service.impl.PrintAnimalToColsoleImp;
import com.arigin.models.service.jsonservice.CreateObjectFromJson;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = null; // оставлен для совместимости с конструкторами

        CreateObjectFromJson createObjectFromJson =
                new CreateObjectFromJson(objectMapper, Constants.RESOURCES_CHARACTERISTICS_OF_ENTITY_JSON, jsonNode);
        EntityCharacteristicsConfig entityCharacteristicsConfig =
                new EntityCharacteristicsConfig(createObjectFromJson);
        PossibilityOfEatingConfig possibilityOfEatingConfig =
                new PossibilityOfEatingConfig(objectMapper, jsonNode,
                        Constants.PATH_TOPOSSIBILLITY_OF_EATING, entityCharacteristicsConfig);

        FieldSizeConfig fieldSizeConfig = new FieldSizeConfig();
        StartInitializationOfAnimalsInGame startInitializationOfAnimalsInGame =
                new StartInitializationOfAnimalsInGame(random, fieldSizeConfig, entityCharacteristicsConfig);

        Island island = new Island(startInitializationOfAnimalsInGame, random, fieldSizeConfig);
        Statistics statistics = new Statistics(island);
        ActionServiceImpl actionService =
                new ActionServiceImpl(island, fieldSizeConfig, possibilityOfEatingConfig, random);
        ChangePropertiesOfEntityInTheEndOfDay changeProperties =
                new ChangePropertiesOfEntityInTheEndOfDay(island);
        PrintAnimalToColsoleImp printAnimalToColsole =
                new PrintAnimalToColsoleImp(island);

        AnyTimeLater anyTimeLater = new AnyTimeLater(
                island,
                changeProperties,
                actionService,
                printAnimalToColsole,
                statistics,
                fieldSizeConfig.getDaysOfLine()
        );

        try {
            anyTimeLater.swichOnGame();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Game loop was interrupted", e);
        }
    }
}