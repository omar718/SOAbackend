package com.soa.project.controller;
import com.soa.project.Entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.soa.project.service.MovieService;
import org.springframework.web.multipart.*;

import java.io.IOException;
import java.util.List;
@RestController
@RequestMapping("/api/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        List<Movie> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovie(@PathVariable int id){
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movie);
    }
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Movie> createMovie(
            @RequestPart Movie movie,
            @RequestPart("poster") MultipartFile posterFile) throws IOException {

        Movie savedMovie = movieService.saveOrUpdateMovie(movie, posterFile);
        return ResponseEntity.ok(savedMovie);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovieMetadata(
            @PathVariable int id,
            @RequestBody Movie movie) {

        Movie existingMovie = movieService.getMovieById(id);
        if (existingMovie == null) {
            return ResponseEntity.notFound().build();
        }

        // Update only metadata fields
        existingMovie.setTitle(movie.getTitle());
        existingMovie.setWatchedDate(movie.getWatchedDate());
        // DON'T update posterPath here

        Movie updatedMovie = movieService.updateMovieC(existingMovie);
        return ResponseEntity.ok(updatedMovie);
    }

    @PutMapping(value = "/{id}", consumes= MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Movie> updateMovie(@PathVariable int id, @RequestPart Movie movie,
                                             @RequestPart("poster") MultipartFile posterFile) throws IOException{
        Movie existingMovie = movieService.getMovieById(id);
        if (existingMovie == null){
            return ResponseEntity.notFound().build();
        }
        movie.setId(id);
        movieService.saveOrUpdateMovie(movie, posterFile);
        return ResponseEntity.ok(movie);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable int id){
        Movie movie = movieService.getMovieById(id);
        if (movie == null){
            return ResponseEntity.notFound().build();
        }
        movieService.deleteMovieById(id);
        return ResponseEntity.noContent().build();
    }


}
