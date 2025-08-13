package com.firstclub.membership.enums;

public enum BillingCycle {
    MONTHLY(100.0, 30L), QUATERLY(350.0, 120L), YEARLY(800.0, 365L);

    private final Double basePrice;
    private final Long days;

    BillingCycle(Double basePrice, Long days) {
        this.basePrice = basePrice;
        this.days = days;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public Long getDays() {
        return days;
    }
}
