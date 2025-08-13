package com.firstclub.membership.util;

import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.Tier;

public class SimplePricingStrategy implements PricingStrategy {

    @Override
    public Double calculatePrice(Tier tier, BillingCycle billingCycle) {
        Double basePrice = billingCycle.getBasePrice();
        Double multipler = tier.getMultiplier();
        return basePrice * multipler;
    }

}
