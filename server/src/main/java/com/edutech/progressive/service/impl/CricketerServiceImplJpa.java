package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.exception.TeamCricketerLimitExceededException;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.VoteRepository;
import com.edutech.progressive.service.CricketerService;

@Service
public class CricketerServiceImplJpa implements CricketerService {

    private final CricketerRepository cricketerRepository;

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    public CricketerServiceImplJpa(
            CricketerRepository cricketerRepository) {

        this.cricketerRepository = cricketerRepository;
    }

    @Override
    public List<Cricketer> getAllCricketers()
            throws SQLException {

        return cricketerRepository.findAll();
    }

    @Override
    public int addCricketer(Cricketer cricketer)
            throws SQLException {

        int teamId = cricketer.getTeamId();

        if (cricketerRepository.countByTeam_TeamId(teamId) >= 11) {
            throw new TeamCricketerLimitExceededException(
                    "Team cannot have more than 11 cricketers");
        }

        return cricketerRepository.save(cricketer).getCricketerId();
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience()
            throws SQLException {

        List<Cricketer> cricketers = cricketerRepository.findAll();

        cricketers.sort(
                Comparator.comparing(Cricketer::getExperience)
        );

        return cricketers;
    }

    @Override
    public void updateCricketer(Cricketer cricketer)
            throws SQLException {

        Cricketer existing =
                cricketerRepository.findByCricketerId(
                        cricketer.getCricketerId());

        if (existing != null
                && existing.getTeamId() != cricketer.getTeamId()
                && cricketerRepository.countByTeam_TeamId(
                        cricketer.getTeamId()) >= 11) {

            throw new TeamCricketerLimitExceededException(
                    "Team cannot have more than 11 cricketers");
        }

        cricketerRepository.save(cricketer);
    }

    @Override
    @Transactional
    public void deleteCricketer(int cricketerId)
            throws SQLException {

        voteRepository.deleteByCricketerId(cricketerId);

        cricketerRepository.deleteById(cricketerId);
    }

    @Override
    public Cricketer getCricketerById(int cricketerId)
            throws SQLException {

        return cricketerRepository.findByCricketerId(cricketerId);
    }

    @Override
    public List<Cricketer> getCricketersByTeam(int teamId)
            throws SQLException {

        return cricketerRepository.findByTeam_TeamId(teamId);
    }
}