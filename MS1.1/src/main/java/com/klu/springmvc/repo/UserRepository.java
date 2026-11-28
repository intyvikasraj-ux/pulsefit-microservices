package com.klu.springmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.springmvc.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	public User findByUsername(String un);

}