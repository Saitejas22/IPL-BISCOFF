package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Date;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.Team;

public class DayTwoTest {

    @Test
    public void testMatchParameterizedConstructor_Day2() {

        Date matchDate = new Date();

        Match match = new Match(
                1,
                101,
                102,
                matchDate,
                "Wankhede Stadium",
                "Team 101 won",
                "Completed",
                101
        );

        assertNotNull(match);
        assertEquals(1, match.getMatchId());
        assertEquals(101, match.getFirstTeamId());
        assertEquals(102, match.getSecondTeamId());
        assertEquals(matchDate, match.getMatchDate());
        assertEquals("Wankhede Stadium", match.getVenue());
        assertEquals("Team 101 won", match.getResult());
        assertEquals("Completed", match.getStatus());
        assertEquals(101, match.getWinnerTeamId());
    }

    @Test
    public void testMatchSettersAndGetters_Day2() {

        Match match = new Match();

        Date matchDate = new Date();

        match.setMatchId(2);
        match.setFirstTeamId(201);
        match.setSecondTeamId(202);
        match.setMatchDate(matchDate);
        match.setVenue("Eden Gardens");
        match.setResult("Team 201 won");
        match.setStatus("Completed");
        match.setWinnerTeamId(201);

        assertEquals(2, match.getMatchId());
        assertEquals(201, match.getFirstTeamId());
        assertEquals(202, match.getSecondTeamId());
        assertEquals(matchDate, match.getMatchDate());
        assertEquals("Eden Gardens", match.getVenue());
        assertEquals("Team 201 won", match.getResult());
        assertEquals("Completed", match.getStatus());
        assertEquals(201, match.getWinnerTeamId());
    }

    @Test
    public void testTeamParameterizedConstructor_Day2() {

        Team team = new Team(
                101,
                "Mumbai Indians",
                "Mumbai",
                "Ambani",
                2008
        );

        assertNotNull(team);
        assertEquals(101, team.getTeamId());
        assertEquals("Mumbai Indians", team.getTeamName());
        assertEquals("Mumbai", team.getLocation());
        assertEquals("Ambani", team.getOwnerName());
        assertEquals(2008, team.getEstablishmentYear());
    }

    @Test
    public void testTeamSettersAndGetters_Day2() {

        Team team = new Team();

        team.setTeamId(102);
        team.setTeamName("Chennai Super Kings");
        team.setLocation("Chennai");
        team.setOwnerName("India Cements");
        team.setEstablishmentYear(2008);

        assertEquals(102, team.getTeamId());
        assertEquals("Chennai Super Kings", team.getTeamName());
        assertEquals("Chennai", team.getLocation());
        assertEquals("India Cements", team.getOwnerName());
        assertEquals(2008, team.getEstablishmentYear());
    }
}