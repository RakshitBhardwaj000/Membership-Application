package com.firstclub.membership.enums;

public enum Tier {
    SILVER(1.0), GOLD(1.5), PLATINUM(2.5);

    private final Double multiplier;

    Tier(Double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }
}
