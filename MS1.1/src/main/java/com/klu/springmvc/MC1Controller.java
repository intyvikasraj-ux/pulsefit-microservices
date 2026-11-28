	package com.klu.springmvc;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;
	
	import com.klu.spring.mvc.service.UserService;
	import com.klu.springmvc.model.User;
	
	@RestController
	public class MC1Controller {
	
	    @Autowired
	    UserService service;
	
	    // TEST
	    @GetMapping("/test")
	    public String test() {
	        return "MS1.1 is Working";
	    }
	
	    // ADD TWO NUMBERS
	    @GetMapping("/add")
	    public String add(@RequestParam("a") int a,
	                      @RequestParam("b") int b) {
	        return "MC1.1 Addition - " + (a + b);
	    }
	
	    // SIGNUP
	    @PostMapping("/signup")
	    public Object signup(@RequestBody User u1) {
	        return service.signup(u1);
	    }
	
	    // SIGNIN
	    @PostMapping("/signin")
	    public Object signin(@RequestBody User u1) {
	        return service.signin(u1);
	    }
	
	    // GET MEMBER BY ID
	    @GetMapping("/members/{id}")
	    public User getMemberById(@PathVariable int id) {
	        return service.getMemberById(id);
	    }
	}