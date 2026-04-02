package com.malavika.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malavika.moviebooking.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
}
