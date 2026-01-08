package com.example.demo.controller;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClient;

import com.example.demo.dto.PostTestDTO;


@Controller
public class TestHttpClientController {

	@ResponseBody
	@GetMapping("/test/http/1")
	public String testRest1() {
		
		RestClient restClient = RestClient.create();
		
		String responseString = restClient.get().uri("https://jsonplaceholder.typicode.com/users")
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.body(String.class);
		
		System.out.println("responseString: " + responseString);
		
		return responseString;
	}
	@ResponseBody
	@PostMapping("/test/http/2")
	public String testRest2() {
		
		RestClient restClient = RestClient.create();
		
		
		PostTestDTO dto = new PostTestDTO();
		dto.setBody("文章66666");
		dto.setTitle("標題77777");
		dto.setUserId(1);
		
		String responseString = restClient.post().uri("https://jsonplaceholder.typicode.com/posts")
		.accept(MediaType.APPLICATION_JSON)
		.body(dto) // request body
		.retrieve()
		.body(String.class);  // response body
		
		System.out.println("responseString: " + responseString);
		
		return responseString;
	}
	
	
	
}

