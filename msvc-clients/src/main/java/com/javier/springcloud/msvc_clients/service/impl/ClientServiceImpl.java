package com.javier.springcloud.msvc_clients.service.impl;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javier.springcloud.msvc_clients.client.UserFeignClient;
import com.javier.springcloud.msvc_clients.model.Client;
import com.javier.springcloud.msvc_clients.model.User;
import com.javier.springcloud.msvc_clients.service.ClientService;

@Service
public class ClientServiceImpl implements ClientService {

	@Autowired
	private UserFeignClient userFeignClient;

	private final SecureRandom secureRandom = new SecureRandom();

	@Override
	public List<Client> findAll() {
		List<User> users = userFeignClient.findAll();
		return users.stream().map(this::toClient).collect(Collectors.toList());
	}

	private Client toClient(User user) {
		String usuario = generateUsuario(user.getNombres(), user.getApellidos());
		String contrasenia = generateRandomPassword(10);
		
		Client client = new Client();
		client.setId(user.getId());
		client.setDni(user.getDni());
		client.setNombres(user.getNombres());
		client.setApellidos(user.getApellidos());
		client.setUsuario(usuario);
		client.setContrasenia(contrasenia);
		return client;
	}

	private String generateUsuario(String nombres, String apellidos) {
		String nombresFormatted = (nombres != null ? nombres.toLowerCase().replaceAll("\\s+", ".") : "");
		String apellidosFormatted = (apellidos != null ? apellidos.toLowerCase().replaceAll("\\s+", ".") : "");
		return nombresFormatted + "." + apellidosFormatted;
	}

	private String generateRandomPassword(int length) {
		byte[] bytes = new byte[length];
		secureRandom.nextBytes(bytes);
		String encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
		return encoded.substring(0, Math.min(length, encoded.length()));
	}
}
