package com.malavika.moviebooking.entity;
import jakarta.persistence.*;
@Entity
public class Movie {

	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private String name;
	    private String language;

	    // getters and setters
	}

