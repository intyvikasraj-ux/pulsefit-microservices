package com.klu.spring.mvc.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.springmvc.model.User;
import com.klu.springmvc.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    @Autowired
    JWTService jwtservice;

    // SIGNUP
    public Object signup(User u1) {

        Map<String, Object> response = new HashMap<>();

        try {
            User u2 = new User();

            u2.setUsername(u1.getUsername());
            u2.setPassword(u1.getPassword());
            u2.setRole(0);

            if (repo.findByUsername(u2.getUsername()) == null) {
                repo.save(u2);

                response.put("code", 200);
                response.put("message", "User Successfully Registered");
            } else {
                response.put("code", 501);
                response.put("message", "User Already Registered");
            }

        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // SIGNIN
    public Object signin(User u1) {

        Map<String, Object> response = new HashMap<>();

        try {
            User user = repo.findByUsername(u1.getUsername());

            if (user == null ||
                !u1.getPassword().equals(user.getPassword())) {

                response.put("code", 502);
                response.put("message", "Authentication Failed");

            } else {
                response.put("code", 200);
                response.put("jwt", jwtservice.generateJWT(user));
            }

        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // GET MEMBER BY ID
    public User getMemberById(int id) {
        return repo.findById(id).orElse(null);
    }
}