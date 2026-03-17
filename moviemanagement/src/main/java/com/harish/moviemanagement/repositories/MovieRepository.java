package com.harish.moviemanagement.repositories;

import com.harish.moviemanagement.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

}
