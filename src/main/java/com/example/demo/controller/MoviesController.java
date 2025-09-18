package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Movie;
import com.example.demo.repository.MoviesRepo;

import ch.qos.logback.core.model.Model;

@Controller
public class MoviesController {
	@Autowired
	MoviesRepo repository;
	
	@GetMapping("/")
	public String loadMain() {
		return "main.html";
	}
	
	@PostMapping("/add-movie")
	public String addMovies(@ModelAttribute Movie movie, ModelMap map) {
		repository.save(movie);
		map.put("message", "Record added successfully");
		return "main.html";
	}
	
	@GetMapping("/add-movie")
	public String loadMovie() {
		return "add.html";
	}
	
	@GetMapping("/view-movies")
	public String viewMovies(ModelMap map) {
		List<Movie> movies=repository.findAll();
		map.put("movies", movies);
		return "movies.html";
	}
	
	@GetMapping("/delete")
	public String deleteMovie(@RequestParam Long id, ModelMap map) {
		repository.deleteById(id);
		map.put("message", "Data deleted successfully");
		return viewMovies(map);
	}
	
	@GetMapping("/edit")
	public String editMovie(@RequestParam Long id,ModelMap map) {
		Movie movie=repository.findById(id).orElseThrow();
		map.put("movie", movie);
		return "edit.html";
	}
	
	@PostMapping("/update-movie")
	public String updateMovie(@ModelAttribute Movie movie,ModelMap map) {
		repository.save(movie);
		map.put("message", "Movie Data Updated Successfully");
		return viewMovies(map);
	}
}
