package com.docker.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.docker.entity.User;
import com.docker.repository.UserRepository;
import com.docker.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository urepo;
	
	@Override
	public User addUser(User user) {
		User savedUser=new User();
		savedUser.setName(user.getName());
		User user1=urepo.save(savedUser);
		return user1;
	}

	@Override
	public List<User> allUsers() {
		return urepo.findAll();
	}

}

