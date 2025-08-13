package com.firstclub.membership.dto;

import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.Tier;

import lombok.Data;

@Data
public class SubscriptionRequest {
    private BillingCycle billingCycle;
    private Tier tier;
}
