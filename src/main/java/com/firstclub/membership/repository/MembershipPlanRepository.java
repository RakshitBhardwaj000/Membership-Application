package com.firstclub.membership.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.Tier;

public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, Long> {

    Optional<MembershipPlan> findByPlanTierAndBillingCycleAndIsActiveTrue(Tier tier, BillingCycle billingCycle);

    List<MembershipPlan> findAllByIsActiveTrue();
}
