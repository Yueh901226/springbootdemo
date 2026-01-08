package com.example.demo.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Messages;
import com.example.demo.service.MessagesService;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;




@Controller
public class MessagesController {
	
	@Autowired
	private MessagesService msgService;
	
	@GetMapping("/msg/add")
	public String addNewMsg(Model model) {
		
		Messages lastestMsg = msgService.findLatest();
        model.addAttribute("lastestMsg", lastestMsg);
		
		return "messages/addMsgView";
	}
	
	// 1.寫 Post 請求，處理前面送過來的表單
	// 2.再改成，新增後，回傳最新的那一筆(DAO -> Service)在下方
	@PostMapping("/msg/addPost")
	public String msgAddPost(@RequestParam String newText, Model model, HttpSession httpSession) {
		
		UUID loginUserId = (UUID)httpSession.getAttribute("loginUserId");
		
		if (loginUserId == null) {
			msgService.addNewMessages(newText);
		}else {
			msgService.addMessagesWithUsers(loginUserId, newText);
		}
				
		Messages lastestMsg = msgService.findLatest();
		
		if(lastestMsg == null) {
			model.addAttribute("errMsg", "目前還沒有資料");
			return "messages/addMsgView";
		}
		
		model.addAttribute("lastestMsg", lastestMsg);
		
		return "messages/addMsgView";
	}
	
	@GetMapping("/msg")
	public String showMsgList(@RequestParam(value="p", defaultValue = "1") Integer pageNum, Model model) {
		
		
		Page<Messages> page = msgService.findMessagesByPage(pageNum);
		
		model.addAttribute("page", page);
		
		return "messages/showMsgView";
	}
	
	@GetMapping("/msg/edit")
	public String editMessages(@RequestParam Integer id, Model model, HttpSession httpSession) {
		
		Messages messages = msgService.findMsgById(id);
		
		if(messages == null) {
			model.addAttribute("errorMsg", "沒有這筆資料");
			return "messages/editMsgView";
		}
		model.addAttribute("messages", messages);	
		
		httpSession.setAttribute("editMsgId", messages.getId());
		
		return "messages/editMsgView";
	}
	
	@PutMapping("/msg/editPost")
	public String msgEditPost(@RequestParam String text, HttpSession httpSession, Model model) {
		
		Integer editMsgId = (Integer) httpSession.getAttribute("editMsgId");
		
		Messages messages = msgService.updateMessagesTextById(editMsgId, text);
		
		if(messages != null) {
			model.addAttribute("updateOK", "修改成功");
			model.addAttribute("messages", messages);
			return "messages/editMsgView";
		}
		
		model.addAttribute("updateError", "沒有這筆資料");
		
		return "messages/editMsgView";
	}
	
	@DeleteMapping("/msg/delete")
	public String deleteMsg(@RequestParam Integer id, HttpSession httpSession) {
		
		UUID loginUserId = (UUID)httpSession.getAttribute("loginUserId");
		
		Messages msg = msgService.findMsgById(id);
		
		if (msg.getUsers() == null) {
			return "401View";
		}
		
		if(msg.getUsers().getId().equals(loginUserId)) {
			
			msgService.deleteMsgById(id);
			return "redirect:/msg";
		}
		
		return "401View";
	}
	
	
	
	
	

}
