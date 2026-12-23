package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.controller.TeamController;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.entity.User;

import javax.persistence.Entity;

public class DayElevenTest {

    @Test
    public void testTeamControllerRestControllerAnnotation_Day11() {

        RestController annotation = TeamController.class.getAnnotation(RestController.class);

        assertNotNull(annotation,
                "TeamController must have @RestController annotation");
    }

    @Test
    public void testEntityClassesHaveEntityAnnotation_Day11() {

        assertNotNull(
                Cricketer.class.getAnnotation(Entity.class),
                "Cricketer must have @Entity annotation");

        assertNotNull(
                Match.class.getAnnotation(Entity.class),
                "Match must have @Entity annotation");

        assertNotNull(
                Team.class.getAnnotation(Entity.class),
                "Team must have @Entity annotation");

        assertNotNull(
                User.class.getAnnotation(Entity.class),
                "User must have @Entity annotation");
    }

    @Test
    public void testTeamComparableByTeamName_Day11() {

        Team team1 = new Team(
                1, "Mumbai Indians", "Mumbai",
                "Mukesh Ambani", 2008);

        Team team2 = new Team(
                2, "Chennai Super Kings", "Chennai",
                "N. Srinivasan", 2008);

        assertTrue(team2.compareTo(team1) < 0);
        assertTrue(team1.compareTo(team2) > 0);
    }

    @Test
    public void testCricketerComparableByExperience_Day11() {

        Cricketer cricketer1 = new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4);

        Cricketer cricketer2 = new Cricketer(
                2, 102, "Babar Azam", 30,
                "Pakistani", 10, "Batsman", 5000, 2);

        assertTrue(cricketer2.compareTo(cricketer1) < 0);
        assertTrue(cricketer1.compareTo(cricketer2) > 0);

        assertEquals(0, cricketer1.compareTo(cricketer1));
    }
}