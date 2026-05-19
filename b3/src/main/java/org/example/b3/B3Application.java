package org.example.b3;

import org.example.b3.entity.Movie;
import org.example.b3.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class B3Application {

    public static void main(String[] args) {
        SpringApplication.run(B3Application.class, args);
    }
    @Bean
    CommandLineRunner init(MovieRepository movieRepository) {
        return args -> {
            movieRepository.save(
                    new Movie("M001", "Inception", "Sci-Fi", 8.8)
            );
            movieRepository.save(new Movie("M002", "Parasite", "Drama", 8.6));
        };
    }


}
