package com.firstclub.membership.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.firstclub.membership.dto.SubscriptionRequest;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.service.SubscriptionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<Subscription> createSubscription(@PathVariable Long userId,
            @RequestBody SubscriptionRequest request) {
        Subscription subscription = subscriptionService.createSubscription(userId, request);
        return ResponseEntity.ok(subscription);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscription> getSubscription(@PathVariable Long id) {
        Subscription subscription = subscriptionService.getSubscription(id);
        return ResponseEntity.ok(subscription);
    }

    @GetMapping("user/{userId}")
    public ResponseEntity<List<Subscription>> getSubscriptionForUser(@PathVariable Long userId) {
        List<Subscription> subscriptions = subscriptionService.getSubscriptionForUser(userId);
        return ResponseEntity.ok(subscriptions);
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<List<Subscription>> updateSubscription(@PathVariable Long userId,
            @RequestBody SubscriptionRequest request) {
        List<Subscription> subscriptions = subscriptionService.updateSubscription(userId, request);
        return ResponseEntity.ok(subscriptions);
    }

    @PutMapping("/cancel/{userId}")
    public ResponseEntity<List<Subscription>> cancelSubscription(@PathVariable Long userId) {
        List<Subscription> subscriptions = subscriptionService.cancelSubscription(userId);
        return ResponseEntity.ok(subscriptions);
    }

    @GetMapping("/plans")
    public ResponseEntity<List<MembershipPlan>> getPlans() {
        List<MembershipPlan> membershipPlans = subscriptionService.getAllPlans();
        return ResponseEntity.ok(membershipPlans);
    }

}
