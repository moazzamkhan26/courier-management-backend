package com.CourierManagement.CourierSystem.User;

import java.util.List;

public interface UserService {

	UserEntity addUser(UserEntity user);
	    List<UserEntity> getAllUsers();
	    UserEntity getUserById(Long id);
	    void deleteUser(Long id);
		UserEntity updateUserStatus(long id, String status);
	}


