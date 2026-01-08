package com.example.demo.controller;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import com.example.demo.model.Users;
import com.example.demo.model.UsersDetail;
import com.example.demo.service.UsersService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class UsersController {

	@Value("${google-client-id:}")
	private String googleClient;

	@Value("${google-redirect-uri:}")
	private String googleRedirectURI;

	@Value("${google-secret:}")
	private String googleSecret;

	@Autowired
	private UsersService usersService;

	@GetMapping("/users/register")
	public String register() {

		return "users/registerView";
	}

	@GetMapping("/users/login")
	public String login() {
		return "users/loginView";
	}

	@PostMapping("/users/loginPost")
	public String loginPost(@RequestParam String username, @RequestParam String pwd, Model model,
			HttpSession httpSession) {

		Users users = usersService.checkLogin(username, pwd);

		if (users != null) {
			model.addAttribute("okMsg", "登入成功");
			httpSession.setAttribute("loginUsername", users.getUsername());
			httpSession.setAttribute("loginUserId", users.getId());
			return "users/loginView";
		}

		model.addAttribute("errorMsg", "帳號或密碼錯誤，請重新輸入");

		return "users/loginView";
	}

	@PostMapping("/users/registerPost")
	public String registerPost(
			@RequestParam String username,
			@RequestParam String pwd,
			Model model) {

		boolean check = usersService.checkUsernameExist(username);

		if (check) {
			model.addAttribute("errorMsg", "此帳號已經存在，請重新輸入");
			return "users/registerView";
		}

		usersService.register(username, pwd);

		model.addAttribute("okMsg", "註冊成功");

		return "users/registerView";
	}

	@GetMapping("/users/logout")
	public String logout(HttpSession httpSession) {

		httpSession.removeAttribute("loginUsername");
		httpSession.removeAttribute("loginUserId");

		return "redirect:/";
	}

	@GetMapping("/users/detail")
	public String usersDetail(HttpSession httpSession, Model model) {

		UUID loginUserId = (UUID) httpSession.getAttribute("loginUserId");

		if (loginUserId == null) {
			// 跳到您沒有權限這個畫面
			return "401View";
		}

		// 有人登入，沒資料跳頁就好；若有資料拿舊資料放到畫面上
		Optional<UsersDetail> optional = usersService.findUsersDetailByUsersId(loginUserId);

		if (optional.isPresent()) {
			model.addAttribute("usersDetail", optional.get());
		}

		return "users/detailView";
	}

	@PostMapping("/users/detailPost")
	public String detailPost(
			HttpSession httpSession,
			@RequestParam String address,
			@RequestParam String phone,
			@RequestParam String cardNum,
			Model model) {

		UUID loginUserId = (UUID) httpSession.getAttribute("loginUserId");

		if (loginUserId == null) {
			return "401View";
		}

		UsersDetail afterUpdate = usersService.saveOrUpdateUsersDetail(loginUserId, address, phone, cardNum);

		model.addAttribute("okMsg", "修改OK");
		model.addAttribute("usersDetail", afterUpdate);

		return "users/detailView";
	}

	@GetMapping("/google/login")
	public String googleLogin() {

		String authURI = "https://accounts.google.com/o/oauth2/v2/auth?" +
				"client_id=" + googleClient +
				"&redirect_uri=" + googleRedirectURI +
				"&response_type=" + "code" +
				"&scope=openid%20email%20profile" +
				"&state=state" +
				"&prompt=select_account";

		return "redirect:" + authURI;
	}

	@GetMapping("/google-callback")
	public String googleCallback(@RequestParam String code) throws JsonMappingException, JsonProcessingException {

		RestClient restClient = RestClient.create();

		// 先組裝 queryString, 準備送出
		String queryString = UriComponentsBuilder.newInstance()
				.queryParam("code", code)
				.queryParam("client_id", googleClient)
				.queryParam("client_secret", googleSecret)
				.queryParam("grant_type", "authorization_code")
				.queryParam("redirect_uri", googleRedirectURI)
				.build()
				.getQuery();

		// 拿 code 交換 token 回來
		String responseBody = restClient.post()
				.uri("https://oauth2.googleapis.com/token")
				.contentType(MediaType.APPLICATION_FORM_URLENCODED)
				.body(queryString)
				.retrieve()
				.body(String.class);

		System.out.println("responseBody: " + responseBody);

		// 解析 JSON 的物件 ObjectMapper
		JsonNode jsonNode = new ObjectMapper().readTree(responseBody);
		String accessToken = jsonNode.get("access_token").asText();
		String idToken = jsonNode.get("id_token").asText();

		// https://www.googleapis.com/auth/userinfo.email
		String resultString = restClient.get()
				.uri("https://www.googleapis.com/oauth2/v1/userinfo?alt=json&access_token=" + accessToken)
				.header("Authorization", "Bearer " + idToken)
				.retrieve()
				.body(String.class);

		System.out.println("resultString: " + resultString);

		JsonNode resultJsonNode = new ObjectMapper().readTree(resultString);
		String userEmail = resultJsonNode.get("email").asText();

		System.out.println("userEmail:" + userEmail);

		// server 加入資料庫，或登入

		return "users/loginView";
	}

}
