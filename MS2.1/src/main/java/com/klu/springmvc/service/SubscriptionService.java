package com.klu.springmvc.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.springmvc.model.Subscription;
import com.klu.springmvc.repo.SubscriptionRepository;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    // Create a new subscription
    public Subscription createSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    // Get all subscriptions
    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    // Get subscription by ID
    public Subscription getSubscriptionById(Long id) {
        return subscriptionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Subscription not found with ID: " + id));
    }

    // Renew subscription
    public Subscription renewSubscription(Long id, LocalDate newEndDate) {

        Subscription subscription = subscriptionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Subscription not found with ID: " + id));

        subscription.setEndDate(newEndDate);
        subscription.setStatus("ACTIVE");

        return subscriptionRepository.save(subscription);
    }

    // Cancel subscription
    public Subscription cancelSubscription(Long id) {

        Subscription subscription = subscriptionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Subscription not found with ID: " + id));

        subscription.setStatus("CANCELLED");

        return subscriptionRepository.save(subscription);
    }
}