package org.example.b3.service;

import lombok.RequiredArgsConstructor;
import org.example.b3.entity.Movie;
import org.example.b3.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    public List<Movie> getMovie(String search) {
        return movieRepository.getMovies(search);
    }
}
