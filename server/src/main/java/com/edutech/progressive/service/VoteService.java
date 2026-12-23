package com.edutech.progressive.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.edutech.progressive.entity.Vote;

public interface VoteService {

    ResponseEntity<List<Vote>> getAllVotes();

    ResponseEntity<Integer> createVote(Vote vote);

    ResponseEntity<Map<String, Long>> getVotesCountOfAllCategories();
}