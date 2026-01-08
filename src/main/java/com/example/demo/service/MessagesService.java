package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.demo.model.Messages;
import com.example.demo.model.MessagesRepository;
import com.example.demo.model.Users;
import com.example.demo.model.UsersRepository;

@Service
public class MessagesService {
	
	@Autowired
	private MessagesRepository msgRepo;
	
	@Autowired
	private UsersRepository userRepo;
	
	public Messages addNewMessages(String text) {
		Messages msg = new Messages();
		msg.setText(text);

		return msgRepo.save(msg);	
	}
	
	public Messages addMessagesWithUsers(UUID loginUserId, String text) {
		
		Optional<Users> option = userRepo.findById(loginUserId);
		
		Messages messages = new Messages();
		
		messages.setText(text);
		messages.setUsers(option.get());
		
		return msgRepo.save(messages);
	}
	
	
	
	public Messages findMsgById(Integer id) {
		Optional<Messages> optional = msgRepo.findById(id);
		
		if(optional.isEmpty()) {

			return null;
		}
	
		
		return optional.get();
	}
	
	public Messages findLatest() {
		
		Pageable pgb = PageRequest.of(0, 1, Direction.DESC, "added");
			
		Page<Messages> page = msgRepo.findLatest(pgb);
		
		List<Messages> resultList = page.getContent();
		
		if(resultList.isEmpty()) {
			return null;
		}
		
		return resultList.get(0);
	}
	
	public Page<Messages> findMessagesByPage(Integer pageNum){
		
		Pageable pgb = PageRequest.of(pageNum-1, 3, Sort.Direction.DESC, "added");
		
		return msgRepo.findAll(pgb);
	}
	
	public Messages updateMessagesTextById(Integer id, String newText) {
		Optional<Messages> optional = msgRepo.findById(id);
		
		if(optional.isPresent()) {
			Messages messages = optional.get();
			messages.setText(newText);
			return msgRepo.save(messages);
		}
		
		return null;
	}
	
	public void deleteMsgById(Integer id) {
		msgRepo.deleteById(id);
	}
	
}
