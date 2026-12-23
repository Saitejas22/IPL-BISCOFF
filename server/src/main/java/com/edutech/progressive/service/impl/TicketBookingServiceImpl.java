package com.edutech.progressive.service.impl;
 
import java.util.List;

import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Match;

import com.edutech.progressive.entity.TicketBooking;

import com.edutech.progressive.repository.MatchRepository;

import com.edutech.progressive.repository.TicketBookingRepository;

import com.edutech.progressive.service.TicketBookingService;
 
@Service

public class TicketBookingServiceImpl implements TicketBookingService {
 
    @Autowired

    private TicketBookingRepository ticketBookingRepository;
 
    @Autowired

    private MatchRepository matchRepository;
 
    @Override

    public List<TicketBooking> getAllTicketBookings() {
 
        return ticketBookingRepository.findAll();

    }
 
    @Override

    public int createBooking(TicketBooking ticketBooking) {
 
        if (ticketBooking == null) {

            throw new IllegalArgumentException(

                    "Ticket booking is required");

        }
 
        if (ticketBooking.getNumberOfTickets() <= 0) {

            throw new IllegalArgumentException(

                    "Number of tickets must be greater than zero");

        }
 
        if (ticketBooking.getMatch() == null) {

            throw new IllegalArgumentException("Match is required");

        }
 
        int matchId = ticketBooking.getMatch().getMatchId();
 
        Optional<Match> optional = matchRepository.findById(matchId);
 
        if (!optional.isPresent()) {

            throw new IllegalArgumentException("Match not found");

        }
 
        Match match = optional.get();
 
        // Day 18: Check match status

        if (match.getStatus() != null &&

                !"Scheduled".equalsIgnoreCase(match.getStatus())) {
 
            throw new IllegalArgumentException(

                    "Tickets can only be booked for scheduled matches");

        }
 
        ticketBooking.setMatch(match);
 
        TicketBooking savedBooking =

                ticketBookingRepository.save(ticketBooking);
 
        return savedBooking.getBookingId();

    }
 
    @Override

    public void cancelBooking(int bookingId) {
 
        Optional<TicketBooking> optional =

                ticketBookingRepository.findById(bookingId);
 
        if (!optional.isPresent()) {

            throw new IllegalArgumentException("Booking not found");

        }
 
        ticketBookingRepository.deleteById(bookingId);

    }
 
    @Override

    public List<TicketBooking> getBookingsByUserEmail(String email) {
 
        return ticketBookingRepository.findByEmail(email);

    }

}
 