package com.edutech.progressive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.TicketBooking;

public interface TicketBookingRepository
        extends JpaRepository<TicketBooking, Integer> {

    List<TicketBooking> findByEmail(String email);

    @Modifying
    @Transactional
    @Query("DELETE FROM TicketBooking t " +
           "WHERE t.match IN (" +
           "SELECT m FROM matches m " +
           "WHERE m.firstTeam.teamId = :teamId " +
           "OR m.secondTeam.teamId = :teamId)")
    void deleteByTeamId(@Param("teamId") int teamId);

    @Modifying
    @Transactional
    @Query("DELETE FROM TicketBooking t " +
           "WHERE t.match.matchId = :matchId")
    void deleteByMatchId(@Param("matchId") int matchId);
}
