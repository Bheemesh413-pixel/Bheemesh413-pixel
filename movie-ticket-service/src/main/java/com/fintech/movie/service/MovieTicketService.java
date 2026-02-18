package com.fintech.movie.service;

import com.fintech.movie.dto.BookTicketRequest;
import com.fintech.movie.dto.BookingResponse;
import com.fintech.movie.entity.*;
import com.fintech.movie.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MovieTicketService {

    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;
    private final ShowTimeRepository showTimeRepository;
    private final BookingRepository bookingRepository;

    public MovieTicketService(MovieRepository movieRepository, TheaterRepository theaterRepository,
                              ShowTimeRepository showTimeRepository, BookingRepository bookingRepository) {
        this.movieRepository = movieRepository;
        this.theaterRepository = theaterRepository;
        this.showTimeRepository = showTimeRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<Movie> getActiveMovies() {
        return movieRepository.findByActiveTrue();
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenreAndActiveTrue(genre);
    }

    public List<Movie> getMoviesByLanguage(String language) {
        return movieRepository.findByLanguageAndActiveTrue(language);
    }

    public List<Movie> searchMovies(String title) {
        return movieRepository.findByTitleContainingIgnoreCaseAndActiveTrue(title);
    }

    public List<Theater> getTheatersByCity(String city) {
        return theaterRepository.findByCityAndActiveTrue(city);
    }

    public List<ShowTime> getShowTimes(Long movieId) {
        return showTimeRepository.findByMovieIdAndActiveTrue(movieId);
    }

    public List<ShowTime> getShowTimesByTheater(Long theaterId) {
        return showTimeRepository.findByTheaterIdAndActiveTrue(theaterId);
    }

    public List<ShowTime> getShowTimesByMovieAndTheater(Long movieId, Long theaterId) {
        return showTimeRepository.findByMovieIdAndTheaterIdAndActiveTrue(movieId, theaterId);
    }

    @Transactional
    public BookingResponse bookTickets(BookTicketRequest request) {
        ShowTime showTime = showTimeRepository.findById(request.getShowTimeId())
                .orElseThrow(() -> new RuntimeException("Show time not found"));

        if (showTime.getAvailableSeats() < request.getNumberOfTickets()) {
            throw new RuntimeException("Not enough seats available. Available: " + showTime.getAvailableSeats());
        }

        showTime.setAvailableSeats(showTime.getAvailableSeats() - request.getNumberOfTickets());
        showTimeRepository.save(showTime);

        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setShowTime(showTime);
        booking.setNumberOfTickets(request.getNumberOfTickets());
        booking.setSeatNumbers(request.getSeatNumbers());
        booking.setTotalAmount(showTime.getTicketPrice()
                .multiply(java.math.BigDecimal.valueOf(request.getNumberOfTickets())));
        booking.setBookingRef("BK-" + UUID.randomUUID().toString().substring(0, 10).toUpperCase());
        booking.setTransactionRef(UUID.randomUUID().toString());
        booking = bookingRepository.save(booking);

        return new BookingResponse(booking);
    }

    @Transactional
    public BookingResponse cancelBooking(String bookingRef) {
        Booking booking = bookingRepository.findByBookingRef(bookingRef)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() != Booking.BookingStatus.CONFIRMED) {
            throw new RuntimeException("Booking cannot be cancelled. Current status: " + booking.getStatus());
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        ShowTime showTime = booking.getShowTime();
        showTime.setAvailableSeats(showTime.getAvailableSeats() + booking.getNumberOfTickets());
        showTimeRepository.save(showTime);

        return new BookingResponse(booking);
    }

    public List<BookingResponse> getUserBookings(Long userId) {
        return bookingRepository.findByUserIdOrderByBookedAtDesc(userId)
                .stream()
                .map(BookingResponse::new)
                .collect(Collectors.toList());
    }
}
