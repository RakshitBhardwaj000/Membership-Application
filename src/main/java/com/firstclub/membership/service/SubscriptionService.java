package com.firstclub.membership.service;

import java.util.List;

import com.firstclub.membership.dto.SubscriptionRequest;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.Subscription;

public interface SubscriptionService {
    Subscription createSubscription(Long userId, SubscriptionRequest request);

    Subscription getSubscription(Long id);

    List<Subscription> getSubscriptionForUser(Long userId);

    List<Subscription> updateSubscription(Long userId, SubscriptionRequest request);

    List<Subscription> cancelSubscription(Long userId);

    List<MembershipPlan> getAllPlans();
}
