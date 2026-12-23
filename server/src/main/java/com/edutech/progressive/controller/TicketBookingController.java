package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.TicketBooking;
import com.edutech.progressive.service.TicketBookingService;
import com.edutech.progressive.service.impl.TicketBookingServiceImpl;

@RestController
@RequestMapping("/ticket")
public class TicketBookingController {

    private final TicketBookingService ticketBookingService;

    public TicketBookingController(
            TicketBookingServiceImpl ticketBookingService) {

        this.ticketBookingService = ticketBookingService;
    }

    @GetMapping
    public ResponseEntity<List<TicketBooking>> getAllTicketBookings() {

        try {
            return ResponseEntity.ok(
                    ticketBookingService.getAllTicketBookings());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> createBooking(
            @RequestBody TicketBooking ticketBooking) {

        try {
            int bookingId = ticketBookingService.createBooking(ticketBooking);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(bookingId);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable int bookingId) {

        try {
            ticketBookingService.cancelBooking(bookingId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{email}")
    public ResponseEntity<List<TicketBooking>> getBookingsByUserEmail(
            @PathVariable String email) {

        try {
            return ResponseEntity.ok(
                    ticketBookingService.getBookingsByUserEmail(email));

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}