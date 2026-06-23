package com.springbootec2.demo.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.springbootec2.demo.entities.User;
import com.springbootec2.demo.repositories.UserRepo;
import com.springbootec2.demo.servicesImpl.UserServiceImpls;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class UserServiceImplsTest {
	
	@Mock
	UserRepo userRepo ;
	
	@InjectMocks
	UserServiceImpls userService ;
	
	@Test
	void getUserShouldgetUserData()
	{
		Long userId=123l ;
		User user = new User(1231,"Ganesha","741258");
		Mockito.when(userRepo.findById(userId).get()).thenReturn(user) ;
		User user2 = userService.getUser(userId);
		Assertions.assertEquals(user.getName(),user2.getName()) ;
		
	}

}
