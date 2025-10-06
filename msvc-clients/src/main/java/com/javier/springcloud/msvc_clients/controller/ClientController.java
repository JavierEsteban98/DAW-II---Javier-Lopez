package com.javier.springcloud.msvc_clients.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javier.springcloud.msvc_clients.model.Client;
import com.javier.springcloud.msvc_clients.service.ClientService;

@RestController
@RequestMapping("/clients")
public class ClientController {

	@Autowired
	private ClientService service;

	@GetMapping
	public List<Client> listar() {
		return service.findAll();
	}
}
