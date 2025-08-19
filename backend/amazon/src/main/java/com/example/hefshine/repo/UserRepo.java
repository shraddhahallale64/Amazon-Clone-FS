package com.example.hefshine.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hefshine.model.User;

public interface UserRepo extends JpaRepository<User, Integer>{
int countByUsername(String username);
public User findByUsername(String username);
}
