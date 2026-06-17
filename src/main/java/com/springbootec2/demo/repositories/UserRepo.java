package com.springbootec2.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springbootec2.demo.entities.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

}
