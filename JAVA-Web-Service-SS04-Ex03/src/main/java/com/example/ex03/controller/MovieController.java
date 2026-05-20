package com.example.ex03.controller;

import com.example.ex03.model.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    List<Movie> MOCK_DATABASE = new ArrayList<>();
    public MovieController() {
        MOCK_DATABASE.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        MOCK_DATABASE.add(new Movie("M002", "Parasite", "Drama", 8.6));
        MOCK_DATABASE.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.6));
    }
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable String id) {
        return MOCK_DATABASE.stream().filter(movie -> movie.getMovieId().
                equals(id)).findFirst().orElse(null);

    }


    @GetMapping
    public List<Movie> getMoviesByGenres(@RequestParam(value = "genre",required = false) String genre) {
       if(genre == null || genre.isEmpty()) {
           return MOCK_DATABASE;
       }

       return MOCK_DATABASE.stream().filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
               .collect(Collectors.toList());
    }
}
