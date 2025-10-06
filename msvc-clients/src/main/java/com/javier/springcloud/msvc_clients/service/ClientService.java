package com.javier.springcloud.msvc_clients.service;

import com.javier.springcloud.msvc_clients.model.Client;

import java.util.List;

public interface ClientService {
	List<Client> findAll();
}
