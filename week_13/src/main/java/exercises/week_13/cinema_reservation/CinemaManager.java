package exercises.week_13.cinema_reservation;
package com.example.cinema.manager;

import com.example.cinema.repository.MovieRepository;
import com.example.cinema.service.ReservationService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CinemaManager {

    private final ReservationService reservationService;

    @Autowired
    private MovieRepository movieRepository;

    public CinemaManager(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @Autowired
    public void init(MovieRepository movieRepository) {
        reservationService.setMovieRepository(movieRepository);
    }

    @PostConstruct
    public void start() {

        System.out.println("Movie: " + movieRepository.getMovieDetails());
        System.out.println(reservationService.reserveTicket());

    }

}