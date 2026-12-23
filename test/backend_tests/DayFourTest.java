package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.impl.CricketerServiceImplArraylist;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;

public class DayFourTest {

    @Test
    public void testAddAndGetAllTeamsFromArrayList_Day4() {

        TeamServiceImplArraylist service = new TeamServiceImplArraylist();

        service.emptyArrayList();

        Team team1 = new Team(
                1,
                "Mumbai Indians",
                "Mumbai",
                "Ambani",
                2008);

        Team team2 = new Team(
                2,
                "Chennai Super Kings",
                "Chennai",
                "India Cements",
                2008);

        int result1 = service.addTeam(team1);
        int result2 = service.addTeam(team2);

        List<Team> teams = service.getAllTeams();

        assertEquals(1, result1);
        assertEquals(2, result2);

        assertNotNull(teams);
        assertEquals(2, teams.size());
        assertEquals("Mumbai Indians", teams.get(0).getTeamName());
        assertEquals("Chennai Super Kings", teams.get(1).getTeamName());
    }

    @Test
    public void testGetAllTeamsSortedByName_Day4() {

        TeamServiceImplArraylist service = new TeamServiceImplArraylist();

        service.emptyArrayList();

        service.addTeam(new Team(
                1, "Mumbai Indians", "Mumbai", "Ambani", 2008));

        service.addTeam(new Team(
                2, "Chennai Super Kings", "Chennai", "India Cements", 2008));

        service.addTeam(new Team(
                3, "Kolkata Knight Riders", "Kolkata", "Shah Rukh Khan", 2008));

        List<Team> teams = service.getAllTeamsSortedByName();

        assertNotNull(teams);
        assertEquals(3, teams.size());

        assertTrue(
                teams.get(0).getTeamName()
                        .compareTo(teams.get(1).getTeamName()) <= 0);

        assertTrue(
                teams.get(1).getTeamName()
                        .compareTo(teams.get(2).getTeamName()) <= 0);
    }

    @Test
    public void testGetAllCricketersSortedByExperience_Day4() {

        CricketerServiceImplArraylist service = new CricketerServiceImplArraylist();

        service.emptyArrayList();

        Cricketer cricketer1 = new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4);

        Cricketer cricketer2 = new Cricketer(
                2, 101, "Rohit Sharma", 38,
                "Indian", 17, "Batsman", 11000, 8);

        Cricketer cricketer3 = new Cricketer(
                3, 102, "Babar Azam", 30,
                "Pakistani", 10, "Batsman", 5000, 2);

        service.addCricketer(cricketer1);
        service.addCricketer(cricketer2);
        service.addCricketer(cricketer3);

        List<Cricketer> cricketers = service.getAllCricketersSortedByExperience();

        assertNotNull(cricketers);
        assertEquals(3, cricketers.size());

        assertTrue(
                cricketers.get(0).getExperience() <= cricketers.get(1).getExperience());

        assertTrue(
                cricketers.get(1).getExperience() <= cricketers.get(2).getExperience());
    }
}