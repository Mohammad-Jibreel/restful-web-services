package com.in28minutes.restfull_web.restful_web_services.user.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in28minutes.restfull_web.restful_web_services.user.User;

public interface UserRepository extends JpaRepository<User, Integer> {
 
}
