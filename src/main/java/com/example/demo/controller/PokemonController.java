package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.Pokemon;
import com.example.demo.model.PokemonRepository;

@Controller
public class PokemonController {

	@Autowired
	private PokemonRepository pokeRepo;

	@GetMapping("/pokemons/index")
	public String allPokemon(Model model) {
		
		List<Pokemon> pokemonList = pokeRepo.findAll();	
		
		if(pokemonList.isEmpty()) {

			model.addAttribute("emptyData", true);
		}else {
			model.addAttribute("emptyData", false);
			model.addAttribute("pokemonList", pokemonList);
		}

		return "pokemons/showPokemonView";
	}
}
