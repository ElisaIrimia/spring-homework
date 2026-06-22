package exercises.week_13.cinema_reservation;

package com.example.cinema.repository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class MovieRepository {

    @Value("${movie.name}")
    private String movieName;

    @Value("${movie.time}")
    private String movieTime;

    public String getMovieDetails() {
        return movieName + " at " + movieTime;
    }

}