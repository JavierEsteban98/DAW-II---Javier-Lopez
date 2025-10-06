package com.javier.springcloud.msvc_users.repository;

import com.javier.springcloud.msvc_users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
}