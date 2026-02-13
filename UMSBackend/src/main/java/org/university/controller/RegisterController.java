package org.university.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.university.dto.TokenDto;
import org.university.dto.UserCreateRequest;
import org.university.entity.User;
import org.university.exception.ValidationException;
import org.university.repository.UserRepository;
import org.university.security.AuthRequest;
import org.university.security.JwtService;
import org.university.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@SecurityRequirement(name = "BearerAuth")
@CrossOrigin(origins = "http://localhost:8080")
@SecurityRequirement(name = "BearerAuth")
public class RegisterController {
	private UserService userService;
	private AuthenticationManager authManager;
	private JwtService jwtService;

	@Autowired
	private UserRepository urepo;

	public RegisterController(UserService userService, AuthenticationManager authManager, JwtService jwtService) {
		super();
		this.userService = userService;
		this.authManager = authManager;
		this.jwtService = jwtService;
	}


	@PostMapping("/register")
	public ResponseEntity<Map<String, Object>> registerUser(@Valid @RequestBody UserCreateRequest request,
			BindingResult br) {
		if (br.hasErrors()) {
			throw new ValidationException(br.getFieldErrors());
		}

		User created = userService.registetr(request); // <-- returns saved user
		Map<String, Object> body = new HashMap<>();
		body.put("message", "user register successfully");
		body.put("userId", created.getId()); // <-- include the id

		return ResponseEntity.status(HttpStatus.CREATED).body(body);
	}

	@PostMapping("/token")
	public TokenDto authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
		System.out.println(authRequest.getUsername() + " " + authRequest.getPassword());
		Authentication authentication = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		System.out.println("hello");
		if (authentication.isAuthenticated()) {
			System.out.println("In authentication");
			List<String> roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
			String token = jwtService.generateToken(authRequest.getUsername(), roles);
			System.out.println(token);
			TokenDto dto = new TokenDto();
			dto.setToken(token);
			dto.setRole(roles.toArray(String[]::new));
			dto.setUsername(authRequest.getUsername());
			return dto;
		} else {
			throw new UsernameNotFoundException("Invalid User request");
		}
	}

	@GetMapping("/allusers")
	@ResponseStatus(HttpStatus.OK)
	public List<User> getAllUsers() {
		return urepo.findAll();
	}
}