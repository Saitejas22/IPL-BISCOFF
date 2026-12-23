package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.exception.NoMatchesFoundException;
import com.edutech.progressive.service.impl.MatchServiceImplJpa;

@RestController
@RequestMapping("/match")
public class MatchController {

    private final MatchServiceImplJpa matchService;

    public MatchController(MatchServiceImplJpa matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {
        try {
            return ResponseEntity.ok(matchService.getAllMatches());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{matchId}")
    public ResponseEntity<Match> getMatchById(
            @PathVariable int matchId) {
        try {
            return ResponseEntity.ok(matchService.getMatchById(matchId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> addMatch(@RequestBody Match match) {
        try {
            int id = matchService.addMatch(match);
            return ResponseEntity.status(HttpStatus.CREATED).body(id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{matchId}")
    public ResponseEntity<Void> updateMatch(
            @PathVariable int matchId,
            @RequestBody Match match) {
        try {
            match.setMatchId(matchId);
            matchService.updateMatch(match);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{matchId}")
    public ResponseEntity<Void> deleteMatch(
            @PathVariable int matchId) {
        try {
            matchService.deleteMatch(matchId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getAllMatchesByStatus(
            @PathVariable String status) {
        try {
            return ResponseEntity.ok(
                    matchService.getAllMatchesByStatus(status));
        } catch (NoMatchesFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}