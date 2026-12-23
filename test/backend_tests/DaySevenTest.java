package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.dao.TeamDAO;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.impl.TeamServiceImplJdbc;

public class DaySevenTest {

    @Test
    public void testGetAllTeamsFromJdbcService_Day7() throws SQLException {

        Team team1 = new Team(
                1, "Chennai Super Kings", "Chennai",
                "N. Srinivasan", 2008);

        Team team2 = new Team(
                2, "Mumbai Indians", "Mumbai",
                "Mukesh Ambani", 2008);

        List<Team> teams = new ArrayList<>();
        teams.add(team1);
        teams.add(team2);

        TeamDAO teamDAO = new TeamDAO() {

            @Override
            public List<Team> getAllTeams() throws SQLException {
                return teams;
            }

            @Override
            public int addTeam(Team team) throws SQLException {
                return 1;
            }

            @Override
            public Team getTeamById(int teamId) throws SQLException {
                return null;
            }

            @Override
            public void updateTeam(Team team) throws SQLException {
            }

            @Override
            public void deleteTeam(int teamId) throws SQLException {
            }
        };

        TeamServiceImplJdbc service = new TeamServiceImplJdbc(teamDAO);

        List<Team> result = service.getAllTeams();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Chennai Super Kings",
                result.get(0).getTeamName());
        assertEquals("Mumbai Indians",
                result.get(1).getTeamName());
    }

    @Test
    public void testAddTeamThroughJdbcService_Day7() throws SQLException {

        Team team = new Team(
                1, "Royal Challengers Bengaluru", "Bengaluru",
                "United Spirits", 2008);

        TeamDAO teamDAO = new TeamDAO() {

            @Override
            public int addTeam(Team team) throws SQLException {
                return 1;
            }

            @Override
            public List<Team> getAllTeams() throws SQLException {
                return new ArrayList<>();
            }

            @Override
            public Team getTeamById(int teamId) throws SQLException {
                return team;
            }

            @Override
            public void updateTeam(Team team) throws SQLException {
            }

            @Override
            public void deleteTeam(int teamId) throws SQLException {
            }
        };

        TeamServiceImplJdbc service = new TeamServiceImplJdbc(teamDAO);

        int result = service.addTeam(team);

        assertEquals(1, result);
    }

    @Test
    public void testGetAllTeamsSortedByName_Day7() throws SQLException {

        Team team1 = new Team(
                1, "Mumbai Indians", "Mumbai",
                "Mukesh Ambani", 2008);

        Team team2 = new Team(
                2, "Chennai Super Kings", "Chennai",
                "N. Srinivasan", 2008);

        Team team3 = new Team(
                3, "Kolkata Knight Riders", "Kolkata",
                "Shah Rukh Khan", 2008);

        List<Team> teams = new ArrayList<>();
        teams.add(team1);
        teams.add(team2);
        teams.add(team3);

        TeamDAO teamDAO = new TeamDAO() {

            @Override
            public List<Team> getAllTeams() throws SQLException {
                return teams;
            }

            @Override
            public int addTeam(Team team) throws SQLException {
                return 1;
            }

            @Override
            public Team getTeamById(int teamId) throws SQLException {
                return null;
            }

            @Override
            public void updateTeam(Team team) throws SQLException {
            }

            @Override
            public void deleteTeam(int teamId) throws SQLException {
            }
        };

        TeamServiceImplJdbc service = new TeamServiceImplJdbc(teamDAO);

        List<Team> result = service.getAllTeamsSortedByName();

        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals("Chennai Super Kings",
                result.get(0).getTeamName());

        assertEquals("Kolkata Knight Riders",
                result.get(1).getTeamName());

        assertEquals("Mumbai Indians",
                result.get(2).getTeamName());
    }
}