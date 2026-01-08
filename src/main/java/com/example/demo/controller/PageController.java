package com.example.demo.controller;

import java.util.List;
import java.util.Optional;
import com.example.demo.model.Phone;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Customer;
import com.example.demo.model.CustomerRepository;
import com.example.demo.model.LoginDAO;
import com.example.demo.model.PcComponent;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
public class PageController {

	private final Phone phone;

	@Autowired
	private CustomerRepository cusRepo;

	private final LoginDAO loginDAO;

	PageController(LoginDAO loginDAO, Phone phone) {
		this.loginDAO = loginDAO;
		this.phone = phone;
	}

	@GetMapping("/home")
	public String home(@RequestHeader("User-Agent") String reqHeaders) {
		System.out.println("reqHeaders: " + reqHeaders);
		return "index";
	}

	@GetMapping("/about")
	public String about(Model model) {

		model.addAttribute("msg1", "安安6666");
		model.addAttribute("msg2", "早安");

		return "aboutPage.html";
	}

	@GetMapping("/about2/{productName}")
	public String about2(@PathVariable String productName, Model model) {

		System.out.println("商品名稱是: " + productName);

		model.addAttribute("msg1", productName);

		return "aboutPage";
	}

	/*
	 * 請求網址
	 * /about3?name=文西&level=5
	 */
	@GetMapping("/about3")
	public String about3(@RequestParam String name, @RequestParam Integer level) {

		System.out.println("name: " + name);
		System.out.println("level: " + level);

		return "aboutPage";
	}

	/*
	 * 請求網址(若請求參數名稱想要讓外面的人看不出來是甚麼)
	 * /about4?nnn=文西&llll=5
	 */
	@GetMapping("/about4")
	public String about4(@RequestParam("nnn") String name, @RequestParam("llll") Integer level) {

		System.out.println("name: " + name);
		System.out.println("level: " + level);

		return "aboutPage";
	}

	@GetMapping("/testForm")
	public String testForm() {
		return "testInput1";
	}

	@PostMapping("/testFormPost")
	public String testPost(@RequestParam("pName") String productName, @RequestParam Integer price) {
		System.out.println("productName: " + productName);
		System.out.println("price: " + price);

		return "aboutPage";
	}

	@GetMapping("/pcForm")
	public String pc() {
		return "pcView";
	}

	@PostMapping("/pcPost")
	public String pcPost(@ModelAttribute PcComponent pcComponent) {

		System.out.println(pcComponent);

		return "pcView";
	}

}
