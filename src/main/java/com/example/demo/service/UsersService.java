package com.example.demo.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.Users;
import com.example.demo.model.UsersDetail;
import com.example.demo.model.UsersDetailRepository;
import com.example.demo.model.UsersRepository;

import jakarta.transaction.Transactional;

@Service
public class UsersService {
	
	@Autowired
	private PasswordEncoder pwdEncoder;
	
	@Autowired
	private UsersRepository usersRepo;
	
	@Autowired
	private UsersDetailRepository usersDetailRepo;
	
	public Users register(String username, String userInputPwd) {
			
		Users users = new Users();
		
		users.setUsername(username);
		users.setPassword(pwdEncoder.encode(userInputPwd));
		
		return usersRepo.save(users);
	}
	
	public boolean checkUsernameExist(String username) {
		Optional<Users> optional = usersRepo.findByUsername(username);
		
		if(optional.isPresent()) {
			return true;
		}
		
		return false;
	}
	
	public Users checkLogin(String usernameInput, String passwordInput) {
		// 先用 findByUsername 找到那筆資料
		Optional<Users> optional = usersRepo.findByUsername(usernameInput);
		
		if (optional.isPresent()) {
			// 再用  pwdEncoder matches 比對密碼	
			Users dbUsers = optional.get();
			boolean result = pwdEncoder.matches(passwordInput, dbUsers.getPassword());
			
			if(result) {
				return dbUsers;
			}
		}
			
		return null;

	}
	
	
	public Optional<UsersDetail> findUsersDetailByUsersId(UUID userId) {
		return usersDetailRepo.findById(userId);
		
	}
	
	
	@Transactional
	public UsersDetail saveOrUpdateUsersDetail(UUID loginUserId, String address, String phone, String cardNum) {
		
		Optional<UsersDetail> optional = usersDetailRepo.findById(loginUserId);
		
		if (optional.isPresent()) {
			UsersDetail detail = optional.get();
			
			detail.setAddress(address);
			detail.setPhone(phone);
			detail.setCardNumber(cardNum);
			
			return usersDetailRepo.save(detail);
		}
		
		UsersDetail detail = new UsersDetail();

		detail.setAddress(address);
		detail.setPhone(phone);
		detail.setCardNumber(cardNum);
		
		detail.setUsers(usersRepo.findById(loginUserId).get());
		return usersDetailRepo.save(detail);
		
	}

}
