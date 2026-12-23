package com.edutech.progressive.entity;

import javax.persistence.*;

@Entity
public class Cricketer implements Comparable<Cricketer> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cricketerId;

    private String cricketerName;
    private int age;
    private String nationality;
    private String role;
    private int experience;
    private int totalRuns;
    private int totalWickets;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    public Cricketer() {
    }

    public Cricketer(int cricketerId, String cricketerName,
                     int age, String nationality, String role,
                     int experience, Team team) {

        this.cricketerId = cricketerId;
        this.cricketerName = cricketerName;
        this.age = age;
        this.nationality = nationality;
        this.role = role;
        this.experience = experience;
        this.team = team;
    }

    public Cricketer(int cricketerId, String cricketerName,
                     int age, String nationality, String role,
                     int experience, int totalRuns,
                     int totalWickets, int teamId) {

        this.cricketerId = cricketerId;
        this.cricketerName = cricketerName;
        this.age = age;
        this.nationality = nationality;
        this.role = role;
        this.experience = experience;
        this.totalRuns = totalRuns;
        this.totalWickets = totalWickets;
        setTeamId(teamId);
    }

    public int getCricketerId() {
        return cricketerId;
    }

    public void setCricketerId(int cricketerId) {
        this.cricketerId = cricketerId;
    }

    public String getCricketerName() {
        return cricketerName;
    }

    public void setCricketerName(String cricketerName) {
        this.cricketerName = cricketerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public void setTotalRuns(int totalRuns) {
        this.totalRuns = totalRuns;
    }

    public int getTotalWickets() {
        return totalWickets;
    }

    public void setTotalWickets(int totalWickets) {
        this.totalWickets = totalWickets;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    @Transient
    public int getTeamId() {
        return team == null ? 0 : team.getTeamId();
    }

    public void setTeamId(int teamId) {
        if (team == null) {
            team = new Team();
        }
        team.setTeamId(teamId);
    }

    @Override
    public int compareTo(Cricketer other) {
        return Integer.compare(this.experience, other.experience);
    }
}