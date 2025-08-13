package com.firstclub.membership.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.firstclub.membership.dto.SubscriptionRequest;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.enums.Tier;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.SubscriptionRepository;
import com.firstclub.membership.service.SubscriptionService;
import com.firstclub.membership.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final UserService userService;
    private final SubscriptionRepository subscriptionRepository;
    private final MembershipPlanRepository membershipPlanRepository;

    @Override
    public Subscription createSubscription(Long userId, SubscriptionRequest request) {
        User user = userService.getUser(userId);
        MembershipPlan membershipPlan = membershipPlanRepository
                .findByPlanTierAndBillingCycleAndIsActiveTrue(request.getTier(), request.getBillingCycle()).get();
        LocalDate starDate = LocalDate.now();
        Subscription subscription = Subscription.builder().user(user).membershipPlan(membershipPlan)
                .startDate(starDate).expiryDate(getExpiryDate(starDate, request.getBillingCycle())).subscriptionStatus(SubscriptionStatus.ACTIVE).build();
        Subscription savedSubscription = subscriptionRepository.saveAndFlush(subscription);
        return savedSubscription;
    }

    @Override
    public Subscription getSubscription(Long id) {
        Subscription subscription = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("subscription not found"));
        return subscription;
    }

    @Override
    public List<Subscription> updateSubscription(Long userId, SubscriptionRequest request) {
        List<Subscription> subscriptions = subscriptionRepository.findByUserId(userId);
        if (subscriptions.isEmpty()) {
            throw new RuntimeException("No subscriptions found for userId: " + userId);
        }
        for (Subscription subscription : subscriptions) {
            Tier tier = Optional.ofNullable(request.getTier()).orElse(subscription.getMembershipPlan().getPlanTier());
            BillingCycle billingCycle = Optional.ofNullable(request.getBillingCycle())
                    .orElse(subscription.getMembershipPlan().getBillingCycle());
            if(Objects.nonNull(request.getBillingCycle())){
                subscription.setExpiryDate(getExpiryDate(LocalDate.now(), billingCycle));
            }
            MembershipPlan membershipPlan = membershipPlanRepository
                    .findByPlanTierAndBillingCycleAndIsActiveTrue(tier, billingCycle).get();
            subscription.setMembershipPlan(membershipPlan);
        }
        List<Subscription> savedSubscriptions = subscriptionRepository.saveAll(subscriptions);
        return savedSubscriptions;
    }

    @Override
    public List<Subscription> cancelSubscription(Long userId) {
        List<Subscription> subscriptions = subscriptionRepository.findByUserId(userId);
        if (subscriptions.isEmpty()) {
            throw new RuntimeException("No subscriptions found for userId: " + userId);
        }
        for (Subscription subscription : subscriptions) {
            subscription.setSubscriptionStatus(SubscriptionStatus.CANCELLED);
        }
        List<Subscription> savedSubscriptions = subscriptionRepository.saveAll(subscriptions);
        return savedSubscriptions;
    }

    @Override
    public List<Subscription> getSubscriptionForUser(Long userId) {
        List<Subscription> subscriptions = subscriptionRepository.findByUserId(userId);
        if (subscriptions.isEmpty()) {
            throw new RuntimeException("No subscriptions found for userId: " + userId);
        }
        return subscriptions;
    }

    @Override
    public List<MembershipPlan> getAllPlans() {
        List<MembershipPlan> membershipPlans = membershipPlanRepository.findAllByIsActiveTrue();
        if (membershipPlans.isEmpty()) {
            throw new RuntimeException("No active membership plans found.");
        }
        return membershipPlans;
    }

    private LocalDate getExpiryDate(LocalDate startDate, BillingCycle billingCycle) {
        return startDate.plusDays(billingCycle.getDays());
    }

}
