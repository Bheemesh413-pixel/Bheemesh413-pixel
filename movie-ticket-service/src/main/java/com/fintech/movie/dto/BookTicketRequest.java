package com.fintech.movie.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookTicketRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Show time ID is required")
    private Long showTimeId;

    @NotNull(message = "Number of tickets is required")
    @Min(value = 1, message = "At least 1 ticket is required")
    private Integer numberOfTickets;

    @NotBlank(message = "Seat numbers are required")
    private String seatNumbers;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getShowTimeId() { return showTimeId; }
    public void setShowTimeId(Long showTimeId) { this.showTimeId = showTimeId; }
    public Integer getNumberOfTickets() { return numberOfTickets; }
    public void setNumberOfTickets(Integer numberOfTickets) { this.numberOfTickets = numberOfTickets; }
    public String getSeatNumbers() { return seatNumbers; }
    public void setSeatNumbers(String seatNumbers) { this.seatNumbers = seatNumbers; }
}
