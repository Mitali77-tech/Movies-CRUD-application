package com.example.demo.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Entity
public class Movie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String description;
	private String imageUrl;
	private Double ratings;
	private String genre;
	private String actor;
	private String actress;
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public Double getRatings() {
		return ratings;
	}
	public String getGenre() {
		return genre;
	}
	public String getActor() {
		return actor;
	}
	public String getActress() {
		return actress;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public void setRatings(Double ratings) {
		this.ratings = ratings;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public void setActor(String actor) {
		this.actor = actor;
	}
	public void setActress(String actress) {
		this.actress = actress;
	}
	
	
}
