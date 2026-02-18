package com.fintech.movie.dto;

import com.fintech.movie.entity.Booking;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponse {

    private Long id;
    private Long userId;
    private String movieTitle;
    private String theaterName;
    private String city;
    private Integer screenNumber;
    private LocalDateTime showDateTime;
    private Integer numberOfTickets;
    private String seatNumbers;
    private BigDecimal totalAmount;
    private String status;
    private String bookingRef;
    private LocalDateTime bookedAt;

    public BookingResponse(Booking booking) {
        this.id = booking.getId();
        this.userId = booking.getUserId();
        this.movieTitle = booking.getShowTime().getMovie().getTitle();
        this.theaterName = booking.getShowTime().getTheater().getName();
        this.city = booking.getShowTime().getTheater().getCity();
        this.screenNumber = booking.getShowTime().getScreenNumber();
        this.showDateTime = booking.getShowTime().getShowDateTime();
        this.numberOfTickets = booking.getNumberOfTickets();
        this.seatNumbers = booking.getSeatNumbers();
        this.totalAmount = booking.getTotalAmount();
        this.status = booking.getStatus().name();
        this.bookingRef = booking.getBookingRef();
        this.bookedAt = booking.getBookedAt();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public String getTheaterName() { return theaterName; }
    public void setTheaterName(String theaterName) { this.theaterName = theaterName; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Integer getScreenNumber() { return screenNumber; }
    public void setScreenNumber(Integer screenNumber) { this.screenNumber = screenNumber; }
    public LocalDateTime getShowDateTime() { return showDateTime; }
    public void setShowDateTime(LocalDateTime showDateTime) { this.showDateTime = showDateTime; }
    public Integer getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(Integer numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    public String getSeatNumbers() { return seatNumbers; }
    public void setSeatNumbers(String seatNumbers) { this.seatNumbers = seatNumbers; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getBookingRef() { return bookingRef; }
    public void setBookingRef(String bookingRef) { this.bookingRef = bookingRef; }
    public LocalDateTime getBookedAt() { return bookedAt; }
    public void setBookedAt(LocalDateTime bookedAt) { this.bookedAt = bookedAt; }
}
