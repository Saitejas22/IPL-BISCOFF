package com.edutech.progressive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Cricketer;

public interface CricketerRepository
        extends JpaRepository<Cricketer, Integer> {

    Cricketer findByCricketerId(int cricketerId);

    List<Cricketer> findByTeam_TeamId(int teamId);

    long countByTeam_TeamId(int teamId);

    @Transactional
    default void deleteByTeamId(int teamId) {

        List<Cricketer> cricketers =
                findByTeam_TeamId(teamId);

        deleteAll(cricketers);
    }
}
