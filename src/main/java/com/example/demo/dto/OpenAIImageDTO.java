package com.example.demo.dto;

import lombok.Data;

@Data
public class OpenAIImageDTO {

	private String model;
	
	private	String prompt;
	
	private String size;
	
}
