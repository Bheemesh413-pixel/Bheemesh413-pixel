package com.fintech.movie.controller;

import com.fintech.movie.dto.BookTicketRequest;
import com.fintech.movie.dto.BookingResponse;
import com.fintech.movie.entity.Movie;
import com.fintech.movie.entity.ShowTime;
import com.fintech.movie.entity.Theater;
import com.fintech.movie.service.MovieTicketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieTicketController {

    private final MovieTicketService movieTicketService;

    public MovieTicketController(MovieTicketService movieTicketService) {
        this.movieTicketService = movieTicketService;
    }

    @GetMapping
    public ResponseEntity<List<Movie>> getMovies() {
        return ResponseEntity.ok(movieTicketService.getActiveMovies());
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Movie>> getByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(movieTicketService.getMoviesByGenre(genre));
    }

    @GetMapping("/language/{language}")
    public ResponseEntity<List<Movie>> getByLanguage(@PathVariable String language) {
        return ResponseEntity.ok(movieTicketService.getMoviesByLanguage(language));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Movie>> search(@RequestParam String title) {
        return ResponseEntity.ok(movieTicketService.searchMovies(title));
    }

    @GetMapping("/theaters/{city}")
    public ResponseEntity<List<Theater>> getTheaters(@PathVariable String city) {
        return ResponseEntity.ok(movieTicketService.getTheatersByCity(city));
    }

    @GetMapping("/shows/{movieId}")
    public ResponseEntity<List<ShowTime>> getShows(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieTicketService.getShowTimes(movieId));
    }

    @GetMapping("/shows/{movieId}/theater/{theaterId}")
    public ResponseEntity<List<ShowTime>> getShowsByMovieAndTheater(@PathVariable Long movieId,
                                                                     @PathVariable Long theaterId) {
        return ResponseEntity.ok(movieTicketService.getShowTimesByMovieAndTheater(movieId, theaterId));
    }

    @PostMapping("/book")
    public ResponseEntity<BookingResponse> bookTickets(@Valid @RequestBody BookTicketRequest request) {
        return ResponseEntity.ok(movieTicketService.bookTickets(request));
    }

    @PostMapping("/cancel/{bookingRef}")
    public ResponseEntity<BookingResponse> cancelBooking(@PathVariable String bookingRef) {
        return ResponseEntity.ok(movieTicketService.cancelBooking(bookingRef));
    }

    @GetMapping("/bookings/{userId}")
    public ResponseEntity<List<BookingResponse>> getUserBookings(@PathVariable Long userId) {
        return ResponseEntity.ok(movieTicketService.getUserBookings(userId));
    }
}
