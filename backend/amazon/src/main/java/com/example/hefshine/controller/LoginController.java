package com.example.hefshine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hefshine.model.LoginReturn;
import com.example.hefshine.repo.UserRepo;
import com.example.hefshine.model.*;
@RestController
@CrossOrigin
@RequestMapping("login")
public class LoginController {
	@Autowired
	UserRepo userRepo;
	
	@RequestMapping("getName{id}")
	public String[] getName(@PathVariable int id)
	{
		com.example.hefshine.model.User user = userRepo.findById(id).get();
		String []sa=new String[1];
		sa[0]=user.getName();
		return sa;
	}
	@RequestMapping("log")
	public LoginReturn login(@RequestBody String[] sa)
	{
		if(sa==null)
			return new LoginReturn(-1,-1,"CurruptData");
		String username=sa[0];
		if(username ==null || username.length()<1)
			return new LoginReturn(-1,-1,"EnterUsername");
		
		String password=sa[1];
		if(password==null || password.length()<1)
			return new LoginReturn(-1,-1, "Enterpassword");
		
	
		int count =userRepo.countByUsername(username);
		
		if(count==0)
		
			return new LoginReturn(-1,-1,"UserNameWrong");
		if(count>1)
			return new LoginReturn(-1,-1,"Something is wrong");
		
	com.example.hefshine.model.User u= userRepo.findByUsername(username);
		if(u.getPassword().equals(password))
		{
			return new LoginReturn(u.getId(), u.getAccountType(),null);
		}
		else
		{
			return new LoginReturn(-1,-1,"PasswordWrong");
		}
		
		
		
		
		
		
		
		
	}
	
	

}
