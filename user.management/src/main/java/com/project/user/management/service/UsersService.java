package com.project.user.management.service;

import org.apache.catalina.User;

import com.project.user.management.dto.UsersRequestDto;
import com.project.user.management.dto.UsersResponseDto;
import com.project.user.management.entity.Users;

import java.util.List;

public interface UsersService {

	String register (UsersRequestDto user);
	UsersResponseDto searchUser(Long id);
	List<UsersResponseDto> viewAllUsers();
	//String updateUser(Users user);
	String deleteUser(Long id);
	String updateUser(Users user);
}
