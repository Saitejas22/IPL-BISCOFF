package com.edutech.progressive;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.service.MatchService;
import com.edutech.progressive.service.TeamService;
import com.edutech.progressive.service.CricketerService;
import com.edutech.progressive.service.impl.MatchServiceImplJpa;
import com.edutech.progressive.service.impl.TeamServiceImplJpa;
import com.edutech.progressive.service.impl.CricketerServiceImplJpa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = IplApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class DayFifteenTest {

    private ObjectMapper objectMapper;

    @Autowired
    MatchRepository matchRepository;
    @Autowired
    TeamRepository teamRepository;
    @Autowired
    CricketerRepository cricketerRepository;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    public void setUp() throws SQLException {
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "root";
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {
            String deleteQuery = "DELETE FROM matches";
            statement.executeUpdate(deleteQuery);

            deleteQuery = "DELETE FROM cricketer";
            statement.executeUpdate(deleteQuery);

            deleteQuery = "DELETE FROM team";
            statement.executeUpdate(deleteQuery);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        MockitoAnnotations.openMocks(this);
    }

    // Helper classes to create Objects
    Team getTeamObject(Integer id, String name) {
        Team team = new Team();
        if (id != null) {
            team.setTeamId(id.intValue());
        }
        team.setTeamName(name);
        team.setLocation("Mumbai");
        team.setOwnerName("Ambani");
        team.setEstablishmentYear(2014);
        return team;
    }

    Cricketer getCricketerObject(Integer id, Team team, String cricketerName, int experience) {
        Cricketer cricketer = new Cricketer();
        if (id != null) {
            cricketer.setCricketerId(id.intValue());
        }
        setDynamicProperty(cricketer, "team", team);
        cricketer.setCricketerName(cricketerName);
        cricketer.setExperience(experience);
        return cricketer;
    }

    Match getMatchObject(Integer id, Team firstTeam, Team secondTeam) {
        Match match = new Match();
        if ( id != null) {
            match.setMatchId(id);
        }
        setDynamicProperty(match, "firstTeam", firstTeam);
        setDynamicProperty(match, "secondTeam", secondTeam);
        match.setMatchDate(new java.util.Date());
        return match;
    }

    public void setDynamicProperty(Object entity, String propertyName, Object value) {
        try {
            Field field = entity.getClass().getDeclaredField(propertyName);
            field.setAccessible(true);
            field.set(entity, value);
        } catch (Exception e) {
            // Handle exception
        }
    }

    

    // Day - 15 Test cases

    @Test
    public void testGetAllMatchesController_Day15() throws Exception {
        MatchService matchService = new MatchServiceImplJpa(matchRepository);
        TeamService teamService = new TeamServiceImplJpa(teamRepository);
        Team team1 = getTeamObject(null, "Mumbai Indians");
        team1.setTeamId(teamService.addTeam(team1));
        Team team2 = getTeamObject(null, "CSK");
        team2.setTeamId(teamService.addTeam(team2));

        Match match1 = getMatchObject(null, team1, team2);
        Match match2 = getMatchObject(null, team2, team1);
        Match match3 = getMatchObject(null, team1, team2);
        matchService.addMatch(match1);
        matchService.addMatch(match2);
        matchService.addMatch(match3);

        List<Match> matchList = matchService.getAllMatches();
        mockMvc.perform(get("/match").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(3));
    }

    @Test
    public void testGetAllMatchesByStatusController_Day15() throws Exception {
        MatchService matchService = new MatchServiceImplJpa(matchRepository);
        TeamService teamService = new TeamServiceImplJpa(teamRepository);
        Team team1 = getTeamObject(null, "Mumbai Indians");
        team1.setTeamId(teamService.addTeam(team1));
        Team team2 = getTeamObject(null, "CSK");
        team2.setTeamId(teamService.addTeam(team2));

        Match match1 = getMatchObject(null, team1, team2);
        match1.setStatus("Scheduled");
        match1.setMatchId(matchService.addMatch(match1));

        mockMvc.perform(get("/match/status/Scheduled").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    public void testUpdateMatch_Day15() throws Exception {
        MatchService matchService = new MatchServiceImplJpa(matchRepository);
        TeamService teamService = new TeamServiceImplJpa(teamRepository);
        Team team1 = getTeamObject(null, "Mumbai Indians");
        team1.setTeamId(teamService.addTeam(team1));
        Team team2 = getTeamObject(null, "CSK");
        team2.setTeamId(teamService.addTeam(team2));

        Match match1 = getMatchObject(null, team1, team2);
        match1.setStatus("Scheduled");
        match1.setMatchId(matchService.addMatch(match1));

        match1.setStatus("Completed");
        matchService.updateMatch(match1);

        Match updatedMatch = matchService.getMatchById(match1.getMatchId());
        assertNotNull(updatedMatch);
        assertEquals("Completed", match1.getStatus());
    }

    @Test
    public void testDeleteMatch_Day15() throws Exception {
        MatchService matchService = new MatchServiceImplJpa(matchRepository);
        TeamService teamService = new TeamServiceImplJpa(teamRepository);
        Team team1 = getTeamObject(null, "Mumbai Indians");
        team1.setTeamId(teamService.addTeam(team1));
        Team team2 = getTeamObject(null, "CSK");
        team2.setTeamId(teamService.addTeam(team2));

        Match match1 = getMatchObject(null, team1, team2);

        int matchId = matchService.addMatch(match1);

        assertNotNull(matchId);

        assertNotEquals(-1, matchId);
        assertNotEquals(0, matchId);

        matchService.deleteMatch(matchId);

        assertNull(matchService.getMatchById(matchId));

    }
}
