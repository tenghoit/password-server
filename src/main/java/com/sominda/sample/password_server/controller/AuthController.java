package com.sominda.sample.password_server.controller;

import com.sominda.sample.password_server.service.PasswordService;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	/**
	 * @param passwordService
	 */
	public AuthController(PasswordService passwordService) {
		super();
		this.passwordService = passwordService;
	}

	PasswordService passwordService;
	
	@ResponseStatus(HttpStatus.OK)
    @GetMapping("")
    public String getAllRequest() {
		ArrayList<String> authorized = this.passwordService.getAuthorized();
        return "Authorized: " + authorized.toString();
    }

	@ResponseStatus(HttpStatus.CREATED)
	@GetMapping("/{name}/{password}")
    public String authenticate(@PathVariable String name, @PathVariable String password){
		String result = this.passwordService.addAuthorized(name, Integer.parseInt(password));
        return result;
    }
}
