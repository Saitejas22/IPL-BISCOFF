package com.edutech.progressive.entity;
 
import java.util.ArrayList;
import java.util.List;
 
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
 
@Entity
public class Team implements Comparable<Team>{
    @Id @GeneratedValue 
    protected  int teamId;
    protected  String teamName;
    protected  String location;
    protected  String ownerName;
    protected  int establishmentYear;
    @OneToMany (mappedBy = "team")
    private List<Cricketer> cricketers;
    @OneToMany (mappedBy = "firstTeam")
    private List<Match> firstMatches;
    @OneToMany (mappedBy = "secondTeam")
    private List<Match> secondMatches;
    @OneToMany (mappedBy = "winnerTeam")
    private List<Match> wonMatches;
    public Team(){
 
    }
 
    public Team(int teamId, String teamName, String location, String ownerName, int establishmentYear) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.location = location;
        this.ownerName = ownerName;
        this.establishmentYear = establishmentYear;
    }
 
    public int getTeamId() {
        return teamId;
    }
 
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
 
    public String getTeamName() {
        return teamName;
    }
 
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
 
    public String getLocation() {
        return location;
    }
 
    public void setLocation(String location) {
        this.location = location;
    }
 
    public String getOwnerName() {
        return ownerName;
    }
 
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
 
    public int getEstablishmentYear() {
        return establishmentYear;
    }
 
    public void setEstablishmentYear(int establishmentYear) {
        this.establishmentYear = establishmentYear;
    }
 
    @Override
    public int compareTo(Team o) {
        return this.teamName.compareTo(o.teamName);
    }
}