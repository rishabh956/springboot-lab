package com.springbootec2.demo.services;

import java.util.List;

import com.springbootec2.demo.entities.User;

public interface UserService {

	public User getUser(Long userId);
	public User createUser(User user);
	public List<User> getAllUser();
	public void deleteUser(Long userId);
	public User updateUser(Long userId,User user);
}
