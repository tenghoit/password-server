package com.sominda.sample.password_server.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PasswordService {
	ArrayList<String> requesters = new ArrayList<String>();
	ArrayList<String> authorized = new ArrayList<String>();
	
	public ArrayList<String> getRequesters(){
		return this.requesters;
	}
	
	public ArrayList<String> getAuthorized(){
		return this.authorized;
	}
	
	public void addRequester(String name) {
		this.requesters.add(name);
	}
	
	public String addAuthorized(String name, int password) {
		int hash = this.getHashCode(name);
		
		if(hash == password) {
			
			if(!this.authorized.contains(name)) {
				this.authorized.add(name);
			}
			return "Authentication Successful";
			
		}else {
			return "Authentication Failed";
		}
	}
	
	public int getHashCode(String name) {
		int hash = name.hashCode();
		return hash;
	}
	
}
