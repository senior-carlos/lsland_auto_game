package com.arigin.config;

import com.arigin.models.abstracts.Entity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PossibilityOfEatingConfig {

    private final Map<Map<Entity, Entity>, Integer> possibilityOfEating;

    public Map<Map<Entity, Entity>, Integer> getPossibilityOfEating() {
        return possibilityOfEating;
    }

    public PossibilityOfEatingConfig(ObjectMapper objectMapper,
                                     JsonNode ignored,
                                     String pathToPossibilityOfEating,
                                     EntityCharacteristicsConfig entityCharacteristicsConfig) {
        this.possibilityOfEating = build(objectMapper, pathToPossibilityOfEating, entityCharacteristicsConfig);
    }

    private Map<Map<Entity, Entity>, Integer> build(ObjectMapper objectMapper,
                                                    String path,
                                                    EntityCharacteristicsConfig config) {
        JsonNode root;
        try {
            root = objectMapper.readTree(new File(path));
        } catch (IOException e) {
            throw new RuntimeException("Error reading " + path, e);
        }

        List<String> from = new ArrayList<>();
        List<String> to = new ArrayList<>();
        List<Integer> percent = new ArrayList<>();
        for (JsonNode node : root) {
            from.add(node.path("from").asText());
            to.add(node.path("to").asText());
            percent.add(node.path("percent").asInt());
        }

        Map<String, Entity> byType = new HashMap<>();
        config.getEntityMapConfig().forEach((type, entity) -> byType.put(type.getType(), entity));

        Map<Map<Entity, Entity>, Integer> result = new HashMap<>();
        for (int i = 0; i < from.size(); i++) {
            Entity eater = byType.get(from.get(i));
            Entity prey = byType.get(to.get(i));
            if (eater == null || prey == null) {
                continue;
            }
            Map<Entity, Entity> pair = new HashMap<>();
            pair.put(eater, prey);
            result.put(pair, percent.get(i));
        }
        return result;
    }
}