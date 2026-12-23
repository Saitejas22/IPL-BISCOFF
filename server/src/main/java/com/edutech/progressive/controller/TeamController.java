package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;
import com.edutech.progressive.service.impl.TeamServiceImplJdbc;
import com.edutech.progressive.service.impl.TeamServiceImplJpa;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
@RestController 
@RequestMapping ("/team")
public class TeamController {
    @Autowired 
    private TeamServiceImplJpa teamServiceImplJpa;
 
    @Autowired 
    private TeamServiceImplArraylist teamServiceImplArraylist;
    @GetMapping ()
    public ResponseEntity<List<Team>> getAllTeams() throws SQLException{
        return ResponseEntity.ok(teamServiceImplJpa.getAllTeams());
    }
    @GetMapping ("{teamId}")
    public ResponseEntity<Team> getTeamById(@PathVariable int teamId) throws SQLException,TeamDoesNotExistException{
        return ResponseEntity.ok(teamServiceImplJpa.getTeamById(teamId));
    }
    @PostMapping ()
    public ResponseEntity<Integer> addTeam(@RequestBody Team team) throws SQLException,TeamDoesNotExistException{
        int n=teamServiceImplJpa.addTeam(team);
        return ResponseEntity.status(201).body(n);
    }
    @PutMapping ("/{teamId}")
    public ResponseEntity<Void> updateTeam(@PathVariable("teamId") int teamId,@RequestBody Team team)throws SQLException {
        team.setTeamId(teamId);
        teamServiceImplJpa.updateTeam(team);
        return ResponseEntity.ok(null);
    }
    @DeleteMapping ("/{teamId}")
    public ResponseEntity<Void> deleteTeam(@PathVariable int teamId)throws SQLException {
        teamServiceImplJpa.deleteTeam(teamId);
        return ResponseEntity.status(204).body(null);
    }
    @GetMapping ("/fromArrayList")
    public ResponseEntity<List<Team>> getAllTeamsFromArrayList() throws SQLException {
        return ResponseEntity.ok(teamServiceImplArraylist.getAllTeams());
    }
    @PostMapping ("/toArrayList")
    public ResponseEntity<Integer> addTeamToArrayList(@RequestBody Team team) {
        return ResponseEntity.status(201).body(teamServiceImplArraylist.addTeam(team));
    }
    @GetMapping ("/fromArrayList/sorted")
    public ResponseEntity<List<Team>> getAllTeamsSortedByNameFromArrayList() {
        return ResponseEntity.ok(teamServiceImplArraylist.getAllTeamsSortedByName());
 
    }
}

