package com.docker.service;

import java.util.List;

import com.docker.entity.User;

public interface UserService {

	public User addUser(User user);
	public List<User>allUsers();
}

