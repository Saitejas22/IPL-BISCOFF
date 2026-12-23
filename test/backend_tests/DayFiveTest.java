package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.impl.CricketerServiceImplArraylist;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;

public class DayFiveTest {

    @Test
    public void testCricketerComparableByExperience_Day5() {

        Cricketer cricketer1 = new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4);

        Cricketer cricketer2 = new Cricketer(
                2, 101, "Rohit Sharma", 38,
                "Indian", 17, "Batsman", 11000, 8);

        assertTrue(cricketer1.compareTo(cricketer2) < 0);
        assertTrue(cricketer2.compareTo(cricketer1) > 0);
    }

    @Test
    public void testTeamComparableByName_Day5() {

        Team team1 = new Team(
                1, "Chennai Super Kings",
                "Chennai", "India Cements", 2008);

        Team team2 = new Team(
                2, "Mumbai Indians",
                "Mumbai", "Ambani", 2008);

        assertTrue(team1.compareTo(team2) < 0);
        assertTrue(team2.compareTo(team1) > 0);
    }

    @Test
    public void testGetAllCricketersSortedByExperience_Day5() {

        CricketerServiceImplArraylist service = new CricketerServiceImplArraylist();

        service.emptyArrayList();

        service.addCricketer(new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4));

        service.addCricketer(new Cricketer(
                2, 101, "Rohit Sharma", 38,
                "Indian", 17, "Batsman", 11000, 8));

        service.addCricketer(new Cricketer(
                3, 102, "Babar Azam", 30,
                "Pakistani", 10, "Batsman", 5000, 2));

        List<Cricketer> result = service.getAllCricketersSortedByExperience();

        assertEquals(3, result.size());

        assertEquals(10, result.get(0).getExperience());
        assertEquals(15, result.get(1).getExperience());
        assertEquals(17, result.get(2).getExperience());
    }
}