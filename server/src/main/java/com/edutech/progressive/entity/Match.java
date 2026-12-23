package com.edutech.progressive.entity;

import java.util.Date;
import javax.persistence.*;

@Entity(name = "matches")
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int matchId;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "firstTeamId")
    private Team firstTeam;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "secondTeamId")
    private Team secondTeam;

    @Temporal(TemporalType.DATE)
    private Date matchDate;

    private String venue;
    private String result;
    private String status;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "winnerTeamId")
    private Team winnerTeam;

    public Match() {
    }

    public Match(int matchId, Team firstTeam, Team secondTeam,
                 Date matchDate, String venue, String result,
                 String status, Team winnerTeam) {

        this.matchId = matchId;
        this.firstTeam = firstTeam;
        this.secondTeam = secondTeam;
        this.matchDate = matchDate;
        this.venue = venue;
        this.result = result;
        this.status = status;
        this.winnerTeam = winnerTeam;
    }

    public Match(int matchId, int firstTeamId, int secondTeamId,
                 Date matchDate, String venue, String result,
                 String status, int winnerTeamId) {

        this.matchId = matchId;
        setFirstTeamId(firstTeamId);
        setSecondTeamId(secondTeamId);
        this.matchDate = matchDate;
        this.venue = venue;
        this.result = result;
        this.status = status;
        setWinnerTeamId(winnerTeamId);
    }

    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public Team getFirstTeam() {
        return firstTeam;
    }

    public void setFirstTeam(Team firstTeam) {
        this.firstTeam = firstTeam;
    }

    public int getFirstTeamId() {
        return firstTeam == null ? 0 : firstTeam.getTeamId();
    }

    public void setFirstTeamId(int firstTeamId) {
        if (firstTeam == null) {
            firstTeam = new Team();
        }
        firstTeam.setTeamId(firstTeamId);
    }

    public Team getSecondTeam() {
        return secondTeam;
    }

    public void setSecondTeam(Team secondTeam) {
        this.secondTeam = secondTeam;
    }

    public int getSecondTeamId() {
        return secondTeam == null ? 0 : secondTeam.getTeamId();
    }

    public void setSecondTeamId(int secondTeamId) {
        if (secondTeam == null) {
            secondTeam = new Team();
        }
        secondTeam.setTeamId(secondTeamId);
    }

    public Date getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(Date matchDate) {
        this.matchDate = matchDate;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Team getWinnerTeam() {
        return winnerTeam;
    }

    public void setWinnerTeam(Team winnerTeam) {
        this.winnerTeam = winnerTeam;
    }

    public int getWinnerTeamId() {
        return winnerTeam == null ? 0 : winnerTeam.getTeamId();
    }

    public void setWinnerTeamId(int winnerTeamId) {
        if (winnerTeam == null) {
            winnerTeam = new Team();
        }
        winnerTeam.setTeamId(winnerTeamId);
    }
}