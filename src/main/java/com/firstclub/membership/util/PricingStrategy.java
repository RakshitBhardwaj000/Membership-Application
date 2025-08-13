package com.firstclub.membership.util;

import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.Tier;

public interface PricingStrategy {

    Double calculatePrice(Tier tier, BillingCycle billingCycle);
}
