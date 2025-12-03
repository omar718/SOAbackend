package com.soa.project.service;

import com.soa.project.Entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soa.project.repo.MovieRepo;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepo movieRepo;
    public List<Movie> getAllMovies(){
        return movieRepo.findAll();
    }
    public Movie getMovieById(int id){
        return movieRepo.findById(id).orElse(null);
    }
    public Movie saveOrUpdateMovie(Movie movie){
        return movieRepo.save(movie);
    }
    public void deleteMovieById(int id){
        movieRepo.findById(id).orElse(null);
        movieRepo.deleteById(id);
    }
}
