package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.ImageAIGeneService;


@Controller
public class AiImageController {

	@Autowired
	private ImageAIGeneService aiService;
	
	
	@GetMapping("/ai/gene")
	public String imageGene() {
		
		return "playAiView";
	}
	
	@PostMapping("/ai/genePost")
	public String genePost(@RequestParam String prompt,Model model) {
		
		String imageURL = aiService.imageGenerator(prompt);
		
		model.addAttribute("imageURL", imageURL);
		
		
		return "playAiView";
	}
	
}
