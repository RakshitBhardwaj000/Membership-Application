package com.firstclub.membership.entity;

import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.Tier;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembershipPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Tier planTier;
    @Enumerated(EnumType.STRING)
    private BillingCycle billingCycle;
    private Double planPrice;
    private Boolean isActive;
}
