package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.dao.MatchDAO;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.service.impl.MatchServiceImplJdbc;

public class DayEightTest {

    @Test
    public void testGetAllMatchesFromJdbcService_Day8() throws SQLException {

        Match match1 = new Match(
                1, 101, 102, null,
                "Chennai", "CSK won",
                "Completed", 101);

        Match match2 = new Match(
                2, 103, 104, null,
                "Mumbai", "MI won",
                "Completed", 103);

        List<Match> matches = new ArrayList<>();
        matches.add(match1);
        matches.add(match2);

        MatchDAO matchDAO = new MatchDAO() {

            @Override
            public List<Match> getAllMatches() throws SQLException {
                return matches;
            }

            @Override
            public int addMatch(Match match) throws SQLException {
                return 1;
            }

            @Override
            public Match getMatchById(int matchId) throws SQLException {
                return null;
            }

            @Override
            public void updateMatch(Match match) throws SQLException {
            }

            @Override
            public void deleteMatch(int matchId) throws SQLException {
            }
        };

        MatchServiceImplJdbc service = new MatchServiceImplJdbc(matchDAO);

        List<Match> result = service.getAllMatches();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(101, result.get(0).getFirstTeamId());
        assertEquals(102, result.get(0).getSecondTeamId());
        assertEquals("Chennai", result.get(0).getVenue());
    }

    @Test
    public void testAddMatchThroughJdbcService_Day8() throws SQLException {

        Match match = new Match(
                1, 101, 102, null,
                "Chennai", "CSK won",
                "Completed", 101);

        MatchDAO matchDAO = new MatchDAO() {

            @Override
            public int addMatch(Match match) throws SQLException {
                return 1;
            }

            @Override
            public List<Match> getAllMatches() throws SQLException {
                return new ArrayList<>();
            }

            @Override
            public Match getMatchById(int matchId) throws SQLException {
                return match;
            }

            @Override
            public void updateMatch(Match match) throws SQLException {
            }

            @Override
            public void deleteMatch(int matchId) throws SQLException {
            }
        };

        MatchServiceImplJdbc service = new MatchServiceImplJdbc(matchDAO);

        Integer result = service.addMatch(match);

        assertNotNull(result);
        assertEquals(1, result);
    }

    @Test
    public void testGetMatchByIdThroughJdbcService_Day8() throws SQLException {

        Match match = new Match(
                10, 201, 202, null,
                "Bengaluru", "RCB won",
                "Completed", 201);

        MatchDAO matchDAO = new MatchDAO() {

            @Override
            public Match getMatchById(int matchId) throws SQLException {
                return match;
            }

            @Override
            public int addMatch(Match match) throws SQLException {
                return 1;
            }

            @Override
            public List<Match> getAllMatches() throws SQLException {
                return new ArrayList<>();
            }

            @Override
            public void updateMatch(Match match) throws SQLException {
            }

            @Override
            public void deleteMatch(int matchId) throws SQLException {
            }
        };

        MatchServiceImplJdbc service = new MatchServiceImplJdbc(matchDAO);

        Match result = service.getMatchById(10);

        assertNotNull(result);
        assertEquals(10, result.getMatchId());
        assertEquals(201, result.getFirstTeamId());
        assertEquals(202, result.getSecondTeamId());
        assertEquals("Bengaluru", result.getVenue());
        assertEquals("RCB won", result.getResult());
        assertEquals("Completed", result.getStatus());
        assertEquals(201, result.getWinnerTeamId());
    }
}