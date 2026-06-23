package com.springbootec2.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootec2.demo.entities.User;
import com.springbootec2.demo.services.UserService;

@RestController
@RequestMapping("/app/user")
public class MyController {
	
	@Autowired 
	UserService userService ;
	
	@GetMapping("/v1")
	String greeting()
	{
		return "Hi From EC2 Instance this is from new Jar" ;
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<User> getOneUser(@PathVariable Long userId)
	{
		User user = userService.getUser(userId) ;
		return new ResponseEntity<>((user),HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user)
	{
		return new ResponseEntity<>(userService.createUser(user),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAllUser()
	{
		List<User> list = userService.getAllUser();
		return new ResponseEntity<>(list,HttpStatus.OK);
		
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUser(@PathVariable Long userId , @RequestBody User user)
	{
		return new ResponseEntity<>(userService.updateUser(userId,user),HttpStatus.OK);
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<User> deleteUser(@PathVariable Long userId)
	{
		userService.deleteUser(userId);
		return new ResponseEntity<>(new User(),HttpStatus.OK);
	}
	
	

}
