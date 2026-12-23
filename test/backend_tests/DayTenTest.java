package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.controller.CricketerController;
import com.edutech.progressive.controller.MatchController;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.User;

public class DayTenTest {

    @Test
    public void testCricketerControllerRestControllerAnnotation_Day10() {

        RestController annotation = CricketerController.class.getAnnotation(RestController.class);

        assertNotNull(annotation,
                "CricketerController must have @RestController annotation");
    }

    @Test
    public void testMatchControllerRestControllerAnnotation_Day10() {

        RestController annotation = MatchController.class.getAnnotation(RestController.class);

        assertNotNull(annotation,
                "MatchController must have @RestController annotation");
    }

    @Test
    public void testCricketerEntityComparableByExperience_Day10() {

        Cricketer cricketer1 = new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4);

        Cricketer cricketer2 = new Cricketer(
                2, 102, "Babar Azam", 30,
                "Pakistani", 10, "Batsman", 5000, 2);

        assertEquals(1, cricketer2.compareTo(cricketer1) < 0 ? 1 : 0);
        assertEquals(1, cricketer1.compareTo(cricketer2) > 0 ? 1 : 0);
    }

    @Test
    public void testMatchAndUserParameterizedConstructors_Day10() {

        Date matchDate = new Date();

        Match match = new Match(
                1, 101, 102, matchDate,
                "Chennai", "CSK won",
                "Completed", 101);

        User user = new User(
                1, "John Doe", "john",
                "password123", "john@example.com", "ADMIN");

        assertNotNull(match);
        assertEquals(1, match.getMatchId());
        assertEquals(101, match.getFirstTeamId());
        assertEquals(102, match.getSecondTeamId());
        assertEquals("Chennai", match.getVenue());
        assertEquals("Completed", match.getStatus());

        assertNotNull(user);
        assertEquals(1, user.getUserId());
        assertEquals("John Doe", user.getFullName());
        assertEquals("john", user.getUsername());
        assertEquals("john@example.com", user.getEmail());
        assertEquals("ADMIN", user.getRole());
    }
}