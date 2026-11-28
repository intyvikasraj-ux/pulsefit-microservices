package com.klu.springmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.springmvc.model.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

}