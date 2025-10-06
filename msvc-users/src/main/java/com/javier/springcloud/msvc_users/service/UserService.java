package com.javier.springcloud.msvc_users.service;

import com.javier.springcloud.msvc_users.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    
    List<User> findAll();
    
    Optional<User> findById(Long id);
    
}