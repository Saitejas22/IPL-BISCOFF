package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.User;

public class DayOneTest {

    @Test
    public void testCricketerParameterizedConstructor_Day1() {

        Cricketer cricketer = new Cricketer(
                1,
                101,
                "Virat Kohli",
                35,
                "Indian",
                15,
                "Batsman",
                13000,
                4
        );

        assertEquals(1, cricketer.getCricketerId());
        assertEquals(101, cricketer.getTeamId());
        assertEquals("Virat Kohli", cricketer.getCricketerName());
        assertEquals(35, cricketer.getAge());
        assertEquals("Indian", cricketer.getNationality());
        assertEquals(15, cricketer.getExperience());
        assertEquals("Batsman", cricketer.getRole());
        assertEquals(13000, cricketer.getTotalRuns());
        assertEquals(4, cricketer.getTotalWickets());
    }

    @Test
    public void testCricketerSettersAndGetters_Day1() {

        Cricketer cricketer = new Cricketer();

        cricketer.setCricketerId(2);
        cricketer.setTeamId(102);
        cricketer.setCricketerName("Rohit Sharma");
        cricketer.setAge(38);
        cricketer.setNationality("Indian");
        cricketer.setExperience(17);
        cricketer.setRole("Batsman");
        cricketer.setTotalRuns(11000);
        cricketer.setTotalWickets(8);

        assertEquals(2, cricketer.getCricketerId());
        assertEquals(102, cricketer.getTeamId());
        assertEquals("Rohit Sharma", cricketer.getCricketerName());
        assertEquals(38, cricketer.getAge());
        assertEquals("Indian", cricketer.getNationality());
        assertEquals(17, cricketer.getExperience());
        assertEquals("Batsman", cricketer.getRole());
        assertEquals(11000, cricketer.getTotalRuns());
        assertEquals(8, cricketer.getTotalWickets());
    }

    @Test
    public void testUserParameterizedConstructorAndSetters_Day1() {

        User user = new User(
                1,
                "John Doe",
                "john",
                "password123",
                "john@example.com",
                "ADMIN"
        );

        assertEquals(1, user.getUserId());
        assertEquals("John Doe", user.getFullName());
        assertEquals("john", user.getUsername());
        assertEquals("password123", user.getPassword());
        assertEquals("john@example.com", user.getEmail());
        assertEquals("ADMIN", user.getRole());

        user.setFullName("Jane Doe");
        user.setUsername("jane");
        user.setEmail("jane@example.com");
        user.setRole("USER");

        assertEquals("Jane Doe", user.getFullName());
        assertEquals("jane", user.getUsername());
        assertEquals("jane@example.com", user.getEmail());
        assertEquals("USER", user.getRole());
    }
}