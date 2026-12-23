package com.edutech.progressive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.edutech.progressive.dao.CricketerDAO;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.impl.CricketerServiceImplJdbc;

public class DaySixTest {

    @Test
    public void testGetAllCricketersFromJdbcService_Day6() throws SQLException {

        Cricketer cricketer1 = new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4);

        Cricketer cricketer2 = new Cricketer(
                2, 101, "Rohit Sharma", 38,
                "Indian", 17, "Batsman", 11000, 8);

        List<Cricketer> cricketers = new ArrayList<>();
        cricketers.add(cricketer1);
        cricketers.add(cricketer2);

        CricketerDAO cricketerDAO = new CricketerDAO() {

            @Override
            public List<Cricketer> getAllCricketers() throws SQLException {
                return cricketers;
            }

            @Override
            public int addCricketer(Cricketer cricketer) throws SQLException {
                return 1;
            }

            @Override
            public Cricketer getCricketerById(int cricketerId) throws SQLException {
                return cricketer1;
            }

            @Override
            public void updateCricketer(Cricketer cricketer) throws SQLException {
            }

            @Override
            public void deleteCricketer(int cricketerId) throws SQLException {
            }
        };

        CricketerServiceImplJdbc service = new CricketerServiceImplJdbc(cricketerDAO);

        List<Cricketer> result = service.getAllCricketers();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Virat Kohli", result.get(0).getCricketerName());
        assertEquals("Rohit Sharma", result.get(1).getCricketerName());
    }

    @Test
    public void testAddCricketerThroughJdbcService_Day6() throws SQLException {

        Cricketer cricketer = new Cricketer(
                1, 101, "MS Dhoni", 43,
                "Indian", 20, "Wicket Keeper", 10773, 1);

        CricketerDAO cricketerDAO = new CricketerDAO() {

            @Override
            public int addCricketer(Cricketer cricketer) throws SQLException {
                return 1;
            }

            @Override
            public List<Cricketer> getAllCricketers() throws SQLException {
                return List.of();
            }

            @Override
            public Cricketer getCricketerById(int cricketerId) throws SQLException {
                return cricketer;
            }

            @Override
            public void updateCricketer(Cricketer cricketer) throws SQLException {
            }

            @Override
            public void deleteCricketer(int cricketerId) throws SQLException {
            }
        };

        CricketerServiceImplJdbc service = new CricketerServiceImplJdbc(cricketerDAO);

        Integer result = service.addCricketer(cricketer);

        assertNotNull(result);
        assertEquals(1, result);
    }

    @Test
    public void testGetAllCricketersSortedByExperience_Day6() throws SQLException {

        Cricketer cricketer1 = new Cricketer(
                1, 101, "Virat Kohli", 35,
                "Indian", 15, "Batsman", 13000, 4);

        Cricketer cricketer2 = new Cricketer(
                2, 101, "Rohit Sharma", 38,
                "Indian", 17, "Batsman", 11000, 8);

        Cricketer cricketer3 = new Cricketer(
                3, 102, "Babar Azam", 30,
                "Pakistani", 10, "Batsman", 5000, 2);

        List<Cricketer> cricketers = new ArrayList<>();
        cricketers.add(cricketer1);
        cricketers.add(cricketer2);
        cricketers.add(cricketer3);

        CricketerDAO cricketerDAO = new CricketerDAO() {

            @Override
            public List<Cricketer> getAllCricketers() throws SQLException {
                return cricketers;
            }

            @Override
            public int addCricketer(Cricketer cricketer) throws SQLException {
                return 1;
            }

            @Override
            public Cricketer getCricketerById(int cricketerId) throws SQLException {
                return null;
            }

            @Override
            public void updateCricketer(Cricketer cricketer) throws SQLException {
            }

            @Override
            public void deleteCricketer(int cricketerId) throws SQLException {
            }
        };

        CricketerServiceImplJdbc service = new CricketerServiceImplJdbc(cricketerDAO);

        List<Cricketer> result = service.getAllCricketersSortedByExperience();

        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals(10, result.get(0).getExperience());
        assertEquals(15, result.get(1).getExperience());
        assertEquals(17, result.get(2).getExperience());
    }
}