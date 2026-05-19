package org.example.b3.controller;


import lombok.RequiredArgsConstructor;
import org.example.b3.entity.Movie;
import org.example.b3.repository.MovieRepository;
import org.example.b3.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;
    @GetMapping
    public ResponseEntity<List<Movie>> getMovies(@RequestParam(name = "search",defaultValue = "") String search) {
        return ResponseEntity.ok(movieService.getMovie(search));
    }
}