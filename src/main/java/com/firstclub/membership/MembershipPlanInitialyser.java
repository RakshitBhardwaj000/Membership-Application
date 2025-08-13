package com.firstclub.membership;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.enums.BillingCycle;
import com.firstclub.membership.enums.Tier;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.util.PricingStrategy;
import com.firstclub.membership.util.SimplePricingStrategy;

@Component
public class MembershipPlanInitialyser implements CommandLineRunner {

    private final MembershipPlanRepository membershipPlanRepository;
    private final PricingStrategy pricingStrategy;

    public MembershipPlanInitialyser(MembershipPlanRepository membershipPlanRepository) {
        this.membershipPlanRepository = membershipPlanRepository;
        this.pricingStrategy = new SimplePricingStrategy();
    }

    @Override
    public void run(String... args) throws Exception {
        for (BillingCycle billingCycle : BillingCycle.values()) {
            for (Tier tier : Tier.values()) {
                Boolean planExists = membershipPlanRepository
                        .findByPlanTierAndBillingCycleAndIsActiveTrue(tier, billingCycle).isPresent();

                if (!planExists) {
                    MembershipPlan membershipPlan = MembershipPlan.builder().billingCycle(billingCycle).planTier(tier)
                            .isActive(true).build();
                    membershipPlan.setPlanPrice(pricingStrategy.calculatePrice(tier, billingCycle));
                    membershipPlanRepository.saveAndFlush(membershipPlan);
                }
            }
        }
    }

}
