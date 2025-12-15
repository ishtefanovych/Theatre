package com.example.theatre_kefteme.dto;

import lombok.Data;

@Data
public class TicketRequest {

    private Integer showId;
    private String seatNumber;
}
