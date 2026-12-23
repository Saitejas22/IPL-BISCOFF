package com.edutech.progressive.service.impl;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.repository.VoteRepository;
import com.edutech.progressive.service.VoteService;

@Service
public class VoteServiceImpl implements VoteService {

    @Autowired
    private VoteRepository voteRepository;

    @Override
    public ResponseEntity<List<Vote>> getAllVotes() {
        return ResponseEntity.ok(voteRepository.findAll());
    }

    @Override
    public ResponseEntity<Integer> createVote(Vote vote) {

        Vote savedVote = voteRepository.save(vote);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedVote.getVoteId());
    }

    @Override
    public ResponseEntity<Map<String, Long>> getVotesCountOfAllCategories() {

        Map<String, Long> counts = new LinkedHashMap<>();

        counts.put("Team", voteRepository.countByCategory("Team"));
        counts.put("Batsman", voteRepository.countByCategory("Batsman"));
        counts.put("Bowler", voteRepository.countByCategory("Bowler"));
        counts.put("All-rounder", voteRepository.countByCategory("All-rounder"));
        counts.put("Wicketkeeper", voteRepository.countByCategory("Wicketkeeper"));

        return ResponseEntity.ok(counts);
    }
}