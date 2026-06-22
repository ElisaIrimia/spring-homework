package exercises.week_13.cinema_reservation;

package com.example.cinema.service;

import com.example.cinema.repository.MovieRepository;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    private MovieRepository movieRepository;

    public ReservationService() {
    }

    public void setMovieRepository(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public String reserveTicket() {
        return "Reservation confirmed for " + movieRepository.getMovieDetails();
    }

}