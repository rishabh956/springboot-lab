package com.springbootec2.demo.servicesImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.springbootec2.demo.entities.User;
import com.springbootec2.demo.repositories.UserRepo;
import com.springbootec2.demo.services.UserService;

@Service
public class UserServiceImpls implements UserService {

	@Autowired
	UserRepo userRepo ;
	
	@Override
	@Cacheable(value = "userdata", key = "#userId")
	public User getUser(Long userId) {
		// TODO Auto-generated method stub
		return userRepo.findById(userId).get();
	}

	@Override
	public User createUser(User user) {
		// TODO Auto-generated method stub
		return userRepo.save(user);
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}

	@Override
	@CacheEvict(value = "userdata", key = "#userId")
	public void deleteUser(Long userId) {
		// TODO Auto-generated method s
		userRepo.deleteById(userId);

	}
	
	@CachePut(value = "userdata", key = "#userId")
	public User updateUser(Long userId,User userUd)
	{
		//User user = userRepo.findById(userId).get();
		userUd.setUserId(userId);
		return userRepo.save(userUd);
	}

}
