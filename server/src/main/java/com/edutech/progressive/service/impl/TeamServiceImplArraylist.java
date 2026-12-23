package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Team;

@Service
public class TeamServiceImplArraylist {

    private List<Team> teams = new ArrayList<>();

    public List<Team> getAllTeams() {
        return teams;
    }

    public int addTeam(Team team) {
        teams.add(team);
        return teams.size();
    }

    public List<Team> getAllTeamsSortedByName() {

        List<Team> sortedTeams = new ArrayList<>(teams);

        Collections.sort(sortedTeams);

        return sortedTeams;
    }

    public void emptyArrayList() {
        teams.clear();
    }
}