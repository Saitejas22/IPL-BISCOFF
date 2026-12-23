package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Team;

public class TeamDAOImpl implements TeamDAO {

    private Connection connection;

    public TeamDAOImpl(Connection connection) {
        this.connection = connection;
    }

    // 1. Add a new team
    @Override
    public int addTeam(Team team) {

        String sql = "INSERT INTO Teams (teamName) VALUES (?)";

        try (PreparedStatement ps = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, team.getTeamName());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // 2. Delete a team
    @Override
    public void deleteTeam(int teamId) {

        String sql = "DELETE FROM Teams WHERE teamId = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, teamId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Retrieve all teams
    @Override
    public List<Team> getAllTeams() {

        List<Team> teams = new ArrayList<>();

        String sql = "SELECT * FROM Teams";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Team team = new Team();

                team.setTeamId(rs.getInt("teamId"));
                team.setTeamName(rs.getString("teamName"));

                teams.add(team);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return teams;
    }

    // 4. Retrieve team by ID
    @Override
    public Team getTeamById(int teamId) {

        String sql = "SELECT * FROM Teams WHERE teamId = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, teamId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Team team = new Team();

                    team.setTeamId(rs.getInt("teamId"));
                    team.setTeamName(rs.getString("teamName"));

                    return team;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 5. Update an existing team
    @Override
    public void updateTeam(Team team) {

        String sql = "UPDATE Teams SET teamName = ? WHERE teamId = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, team.getTeamName());
            ps.setInt(2, team.getTeamId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
