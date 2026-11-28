package com.klu.springmvc.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.springmvc.model.Subscription;
import com.klu.springmvc.service.SubscriptionService;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    // Create a new subscription
    @PostMapping
    public Subscription createSubscription(
            @RequestBody Subscription subscription) {

        return subscriptionService.createSubscription(subscription);
    }

    // Get all subscriptions
    @GetMapping
    public List<Subscription> getAllSubscriptions() {

        return subscriptionService.getAllSubscriptions();
    }

    // Get subscription by ID
    @GetMapping("/{id}")
    public Subscription getSubscriptionById(
            @PathVariable Long id) {

        return subscriptionService.getSubscriptionById(id);
    }

    // Renew subscription
    @PutMapping("/{id}/renew")
    public Subscription renewSubscription(
            @PathVariable Long id,
            @RequestParam String newEndDate) {

        LocalDate date = LocalDate.parse(newEndDate);

        return subscriptionService.renewSubscription(id, date);
    }

    // Cancel subscription
    @PutMapping("/{id}/cancel")
    public Subscription cancelSubscription(
            @PathVariable Long id) {

        return subscriptionService.cancelSubscription(id);
    }
}


