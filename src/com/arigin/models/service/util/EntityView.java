package com.arigin.models.service.util;

import com.arigin.models.abstracts.Entity;
import com.arigin.models.herbivores.*;
import com.arigin.models.plants.Plants;
import com.arigin.models.predators.*;

public final class EntityView {
    private EntityView() {}

    public static String view(Entity entity) {
        return entity == null ? "\uD83D\uDFE6" : view(entity.getClass());
    }

    public static String view(Class<?> clazz) {
        if (clazz == Wolf.class) return "🐺";
        if (clazz == BoaConstrictor.class) return "🐍";
        if (clazz == Fox.class) return "🦊";
        if (clazz == Bear.class) return "🐻";
        if (clazz == Eagle.class) return "🦅";
        if (clazz == Horse.class) return "🐎";
        if (clazz == Deer.class) return "🦌";
        if (clazz == Rabbit.class) return "🐇";
        if (clazz == Mouse.class) return "🐁";
        if (clazz == Goat.class) return "🐐";
        if (clazz == Sheep.class) return "🐑";
        if (clazz == WildBoar.class) return "🐗";
        if (clazz == Buffalo.class) return "🐃";
        if (clazz == Duck.class) return "🦆";
        if (clazz == Caterpillar.class) return "🐛";
        if (clazz == Plants.class) return "🌿";
        return "\uD83D\uDFE6";
    }
}