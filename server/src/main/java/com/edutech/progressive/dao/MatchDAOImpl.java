package com.edutech.progressive.dao;

import java.sql.*;
import java.util.*;
import com.edutech.progressive.entity.Match;

public class MatchDAOImpl implements MatchDAO {

    private Connection connection;

    public MatchDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addMatch(Match match) throws SQLException {

        String sql = "INSERT INTO matches(firstTeamId,secondTeamId,matchDate,venue,result,status,winnerTeamId) VALUES(?,?,?,?,?,?,?)";

        PreparedStatement ps = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, match.getFirstTeamId());
        ps.setInt(2, match.getSecondTeamId());
        ps.setDate(3, new java.sql.Date(match.getMatchDate().getTime()));
        ps.setString(4, match.getVenue());
        ps.setString(5, match.getResult());
        ps.setString(6, match.getStatus());
        ps.setInt(7, match.getWinnerTeamId());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            return rs.getInt(1);
        }

        return -1;
    }

    @Override
    public Match getMatchById(int matchId) throws SQLException {

        String sql = "SELECT * FROM matches WHERE matchId=?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, matchId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Match match = new Match();

            match.setMatchId(rs.getInt("matchId"));
            match.setFirstTeamId(rs.getInt("firstTeamId"));
            match.setSecondTeamId(rs.getInt("secondTeamId"));
            match.setMatchDate(rs.getDate("matchDate"));
            match.setVenue(rs.getString("venue"));
            match.setResult(rs.getString("result"));
            match.setStatus(rs.getString("status"));
            match.setWinnerTeamId(rs.getInt("winnerTeamId"));

            return match;
        }

        return null;
    }

    @Override
    public void updateMatch(Match match) throws SQLException {

        String sql = "UPDATE matches SET firstTeamId=?,secondTeamId=?,matchDate=?,venue=?,result=?,status=?,winnerTeamId=? WHERE matchId=?";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, match.getFirstTeamId());
        ps.setInt(2, match.getSecondTeamId());
        ps.setDate(3, new java.sql.Date(match.getMatchDate().getTime()));
        ps.setString(4, match.getVenue());
        ps.setString(5, match.getResult());
        ps.setString(6, match.getStatus());
        ps.setInt(7, match.getWinnerTeamId());
        ps.setInt(8, match.getMatchId());

        ps.executeUpdate();
    }

    @Override
    public void deleteMatch(int matchId) throws SQLException {

        String sql = "DELETE FROM matches WHERE matchId=?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, matchId);

        ps.executeUpdate();
    }

    @Override
    public List<Match> getAllMatches() throws SQLException {

        List<Match> list = new ArrayList<>();

        String sql = "SELECT * FROM matches";

        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Match match = new Match();

            match.setMatchId(rs.getInt("matchId"));
            match.setFirstTeamId(rs.getInt("firstTeamId"));
            match.setSecondTeamId(rs.getInt("secondTeamId"));
            match.setMatchDate(rs.getDate("matchDate"));
            match.setVenue(rs.getString("venue"));
            match.setResult(rs.getString("result"));
            match.setStatus(rs.getString("status"));
            match.setWinnerTeamId(rs.getInt("winnerTeamId"));

            list.add(match);
        }

        return list;
    }
}