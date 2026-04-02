package com.malavika.moviebooking.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.malavika.moviebooking.entity.Movie;
import com.malavika.moviebooking.repository.MovieRepository;

@Service
public class MovieService {

    @Autowired
    private MovieRepository repo;

    public Movie saveMovie(Movie movie) {
        return repo.save(movie);
    }

    public List<Movie> getAllMovies() {
        return repo.findAll();
    }
}