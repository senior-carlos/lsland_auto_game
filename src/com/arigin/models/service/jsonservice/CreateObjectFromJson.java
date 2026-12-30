package com.arigin.models.service.jsonservice;

import com.arigin.models.abstracts.Entity;
import com.arigin.models.enums.EntityType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CreateObjectFromJson {
    private final List<Entity> listOfEntity;

    public List<Entity> getListOfEntity() {
        return listOfEntity;
    }

    public CreateObjectFromJson(ObjectMapper objectMapper, String path, JsonNode ignored) {
        this.listOfEntity = List.copyOf(createAnimals(objectMapper, path));
    }

    private List<Entity> createAnimals(ObjectMapper objectMapper, String path) {
        JsonNode root;
        try {
            root = objectMapper.readTree(new File(path));
        } catch (IOException e) {
            throw new RuntimeException("Cannot read " + path, e);
        }

        List<Entity> entities = new ArrayList<>();
        for (EntityType type : EntityType.values()) {
            JsonNode node = findNode(root, type.getType());
            if (node == null) {
                throw new IllegalStateException("No JSON for type " + type.getType());
            }
            // node может быть массивом [ { ... } ] — берём первый элемент
            JsonNode objectNode = node.isArray() && node.size() > 0 ? node.get(0) : node;
            try {
                entities.add(objectMapper.treeToValue(objectNode, type.getClazz()));
            } catch (IOException e) {
                throw new RuntimeException("Cannot parse " + type.getType(), e);
            }
        }
        return entities;
    }

    private JsonNode findNode(JsonNode root, String type) {
        for (JsonNode node : root) {
            JsonNode child = node.path(type);
            if (!child.isMissingNode() && !child.isNull()) {
                return child;
            }
        }
        return null;
    }
}