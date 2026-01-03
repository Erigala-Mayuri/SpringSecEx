package com.telusko.SpringSecEx.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.telusko.SpringSecEx.model.Users;
import com.telusko.SpringSecEx.repository.UserRepo;

@Service
public class UserService {
	@Autowired
	private UserRepo repo;
	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	private JWTService jwtService;
	public Users register(Users user)
	{
		return repo.save(user);
		
	}
	public String verify(Users user)
	{
		Authentication authentication=
				authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
		if(authentication.isAuthenticated())
		{
			return jwtService.generateToken(user.getUserName());
		}
		return "fail";
	}

}
