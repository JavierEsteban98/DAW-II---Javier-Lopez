package com.javier.springcloud.msvc_clients.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.javier.springcloud.msvc_clients.model.User;

@FeignClient(name = "msvc-users")
public interface UserFeignClient {

	@GetMapping
	List<User> findAll();

	@GetMapping("/{id}")
	User findById(@PathVariable Long id);
}
