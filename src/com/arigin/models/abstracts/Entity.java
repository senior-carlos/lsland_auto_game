package com.arigin.models.abstracts;

import java.util.Objects;

public abstract class Entity {
    private Double weight;
    private Integer maxCountOfMovesOnField;
    private Integer velocity;
    private Double eatToFull;

    protected Entity(Double weight, Integer maxCountOfMovesOnField, Integer velocity, Double eatToFull) {
        this.weight = weight;
        this.maxCountOfMovesOnField = maxCountOfMovesOnField;
        this.velocity = velocity;
        this.eatToFull = eatToFull;
    }

    protected Entity(Entity other) {
        this(other.weight, other.maxCountOfMovesOnField, other.velocity, other.eatToFull);
    }

    public Entity() {
        this(0.0, 0, 0, 0.0);
    }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Integer getMaxCountOfMovesOnField() { return maxCountOfMovesOnField; }
    public void setMaxCountOfMovesOnField(Integer v) { this.maxCountOfMovesOnField = v; }

    public Integer getVelocity() { return velocity; }
    public void setVelocity(Integer velocity) { this.velocity = velocity; }

    public Double getEatToFull() { return eatToFull; }
    public void setEatToFull(Double eatToFull) { this.eatToFull = eatToFull; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "weight=" + weight +
                ", maxCountOfMovesOnField=" + maxCountOfMovesOnField +
                ", velocity=" + velocity +
                ", eatToFull=" + eatToFull +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entity entity = (Entity) o;
        return Objects.equals(weight, entity.weight)
                && Objects.equals(maxCountOfMovesOnField, entity.maxCountOfMovesOnField)
                && Objects.equals(velocity, entity.velocity)
                && Objects.equals(eatToFull, entity.eatToFull);
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, maxCountOfMovesOnField, velocity, eatToFull);
    }
}