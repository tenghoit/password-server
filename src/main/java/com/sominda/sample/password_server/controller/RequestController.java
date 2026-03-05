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
@RequestMapping("/request")
public class RequestController {
	
	PasswordService passwordService;
	
	public RequestController(PasswordService passwordService) {
		this.passwordService = passwordService;
	}
	
	@ResponseStatus(HttpStatus.OK)
    @GetMapping("")
    public String getAllRequest() {
		ArrayList<String> requesters = this.passwordService.getRequesters();
		return "Requesters: " + requesters.toString();
    }
	
	@ResponseStatus(HttpStatus.OK)
    @GetMapping("/{name}")
    public String getPasswordByName(@PathVariable String name) {
		this.passwordService.addRequester(name);
		int hash = this.passwordService.getHashCode(name);
        return String.valueOf(hash);
    }
}
