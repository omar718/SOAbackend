package com.soa.project.service;

import com.soa.project.Entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soa.project.repo.MovieRepo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
public class MovieService {
    @Autowired
    private MovieRepo movieRepo;
    final String UPLOAD_DIR = "C:\\Users\\Asus\\Desktop\\posters";
    public List<Movie> getAllMovies(){
        return movieRepo.findAll();
    }
    public Movie getMovieById(int id){
        return movieRepo.findById(id).orElse(null);
    }
    public Movie saveOrUpdateMovie(Movie movie, MultipartFile posterFile) throws IOException {
        // Save file to filesystem
        String filename = UUID.randomUUID() + "_" + posterFile.getOriginalFilename();
        Path filePath = Paths.get(UPLOAD_DIR + filename);

        Files.createDirectories(filePath.getParent());
        Files.copy(posterFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        movie.setPosterPath(UPLOAD_DIR + filename);

        return movieRepo.save(movie);
    }
    public Movie updateMovieC(Movie movie){
        return movieRepo.save(movie);
    }
    public void deleteMovieById(int id){
        movieRepo.findById(id).orElse(null);
        movieRepo.deleteById(id);
    }

}
