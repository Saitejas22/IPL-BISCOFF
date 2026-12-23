package com.edutech.progressive.service;

import java.sql.SQLException;
import java.util.List;

import com.edutech.progressive.entity.Team;

public interface TeamService {

    List<Team> getAllTeams() throws SQLException;

    int addTeam(Team team) throws SQLException;

    List<Team> getAllTeamsSortedByName() throws SQLException;

    Team getTeamById(int teamId) throws SQLException;

    void updateTeam(Team team) throws SQLException;

    void deleteTeam(int teamId) throws SQLException;
}