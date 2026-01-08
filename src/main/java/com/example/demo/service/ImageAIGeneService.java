package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.demo.dto.OpenAIImageDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ImageAIGeneService {

	@Value("${openaikey:}")
	private String openAIKey;

	public String imageGenerator(String prompt) {

		RestClient restclient = RestClient.create();

		OpenAIImageDTO dto = new OpenAIImageDTO();
		dto.setModel("dall-e-2");
		dto.setPrompt(prompt);
		dto.setSize("256x256");

		String reponseString = restclient.post().uri("https://api.openai.com/v1/images/generations")
				.header("Authorization", "Bearer " + openAIKey)
				.body(dto)
				.retrieve()
				.body(String.class);

		ObjectMapper objMapper = new ObjectMapper();

		try {
			JsonNode jsonNode = objMapper.readTree(reponseString);
			String imageURL = jsonNode.get("data").get(0).get("url").asText();

			return imageURL;
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

}