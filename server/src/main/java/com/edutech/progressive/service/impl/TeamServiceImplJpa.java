package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.entity.Cricketer;

import com.edutech.progressive.exception.TeamAlreadyExistsException;
import com.edutech.progressive.exception.TeamDoesNotExistException;

import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.VoteRepository;
import com.edutech.progressive.repository.TicketBookingRepository;

import com.edutech.progressive.service.TeamService;

@Service
public class TeamServiceImplJpa implements TeamService {

    private final TeamRepository teamRepository;

    @Autowired
    private CricketerRepository cricketerRepository;

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private TicketBookingRepository ticketBookingRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    public TeamServiceImplJpa(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {

        return teamRepository.findAll();
    }

    @Override
    public int addTeam(Team team) throws SQLException {

        if (teamRepository.findByTeamName(team.getTeamName()) != null) {

            throw new TeamAlreadyExistsException(
                    "Team already exists");
        }

        return teamRepository.save(team).getTeamId();
    }

    @Override
    public List<Team> getAllTeamsSortedByName()
            throws SQLException {

        List<Team> teams = teamRepository.findAll();

        teams.sort(
                Comparator.comparing(Team::getTeamName));

        return teams;
    }

    @Override
    public Team getTeamById(int teamId)
            throws SQLException {

        Team team = teamRepository.findByTeamId(teamId);

        if (team == null) {

            throw new TeamDoesNotExistException(
                    "Team does not exist");
        }

        return team;
    }

    @Override
    public void updateTeam(Team team)
            throws SQLException {

        Team existing =
                teamRepository.findByTeamName(
                        team.getTeamName());

        if (existing != null &&
                existing.getTeamId() != team.getTeamId()) {

            throw new TeamAlreadyExistsException(
                    "Team already exists");
        }

        teamRepository.save(team);
    }

    @Override
    @Transactional
    public void deleteTeam(int teamId)
            throws SQLException {

        // Check whether team exists
        if (!teamRepository.existsById(teamId)) {

            throw new TeamDoesNotExistException(
                    "Team does not exist");
        }

        // Delete associated ticket bookings
        ticketBookingRepository.deleteByTeamId(teamId);

        // Delete votes associated with team
        voteRepository.deleteByTeamId(teamId);

        // Retrieve cricketers belonging to team
        List<Cricketer> cricketers =
                cricketerRepository.findByTeam_TeamId(teamId);

        // Delete votes associated with cricketers
        for (Cricketer cricketer : cricketers) {

            voteRepository.deleteByCricketerId(
                    cricketer.getCricketerId());
        }

        // Delete matches associated with the team
        // Native SQL avoids the invalid JPQL cross join
        entityManager.createNativeQuery(
                "DELETE FROM matches " +
                "WHERE first_team_id = :teamId " +
                "OR second_team_id = :teamId")
                .setParameter("teamId", teamId)
                .executeUpdate();

        // Delete cricketers associated with team
        cricketerRepository.deleteByTeamId(teamId);

        // Finally delete the team
        teamRepository.deleteById(teamId);
    }
}
