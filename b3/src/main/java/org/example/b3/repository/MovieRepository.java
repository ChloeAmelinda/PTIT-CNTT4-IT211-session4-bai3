package org.example.b3.repository;

import org.example.b3.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, String> {
    @Query("select m from Movie m where m.movieId like %:search% or m.genre like %:search%")
    List<Movie> getMovies(@Param("search") String search);
}
