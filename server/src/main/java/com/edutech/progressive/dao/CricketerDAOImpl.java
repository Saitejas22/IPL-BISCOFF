package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Cricketer;

public class CricketerDAOImpl implements CricketerDAO {
    private Connection connection;

    public CricketerDAOImpl ()throws SQLException{
        this.connection=DatabaseConnectionManager.getConnection();
    }
    @Override
    public void deleteCricketer(int cricketerId)throws SQLException {
        // TODO Auto-generated method stub
        
    }

    @Override
    public int addCricketer(Cricketer cricketer)throws SQLException {
        String sql ="Insert into cricketer (cricketer_name, age, nationality,experience,role,total_runs,total_wickets,team_id) values (?,?,?,?,?,?,?,?)";
       try(PreparedStatement ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
        ps.setString(1,cricketer.getCricketerName());
        ps.setInt(2,cricketer.getAge());
        ps.setString(3,cricketer.getNationality());
        ps.setInt(4,cricketer.getExperience());
        ps.setString(5,cricketer.getRole());
        ps.setInt(6,cricketer.getTotalRuns());
         ps.setInt(7,cricketer.getTotalWickets());
          ps.setInt(8,cricketer.getTeamId());
        int affectedRows =ps.executeUpdate();
        if(affectedRows > 0){
            try(ResultSet rs = ps.getGeneratedKeys()){
                if(rs.next()) {
                    return rs.getInt(1);
                }
            }
        }


       }
        return -1;
    }

    @Override
    public List<Cricketer> getAllCricketers()throws SQLException {
        List<Cricketer> cricketers = new ArrayList<>();
        String sql = "Select * from cricketer";
        try(Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                cricketers.add(extractCricketerFromResultset(rs));
            }
        }        return new ArrayList<>();
    }

    @Override
    public Cricketer getCricketerById(int cricketerId)throws SQLException {
       String sql = "select * from crickter where crickter_id = ?";
       try(PreparedStatement ps = connection.prepareStatement(sql)){
        ps.setInt(1,cricketerId);
        try(ResultSet rs = ps.executeQuery()){
            if(rs.next()){
                return extractCricketerFromResultset(rs);
                
            }
        }
    }
    return null;
}

    @Override
    public void updateCricketer(Cricketer cricketer) throws SQLException{
    String sql = "update crickter Set cricketer_name =?, age=?,nationality=?,experience=?,role=?,total_runs=?,total_wickets=?,team_id=?where cricketer_id=?";  
    try(PreparedStatement ps = connection.prepareStatement(sql)){
        ps.setString(1,cricketer.getCricketerName());
        ps.setInt(2,cricketer.getAge());     
         ps.setString(3,cricketer.getNationality());
        ps.setInt(4,cricketer.getExperience());
        ps.setString(5,cricketer.getRole());
        ps.setInt(6,cricketer.getTotalRuns());
         ps.setInt(7,cricketer.getTotalWickets());
          ps.setInt(8,cricketer.getTeamId());
          ps.setInt(9,cricketer.getCricketerId());
          ps.executeUpdate(); 
    }  

}

private Cricketer extractCricketerFromResultset(ResultSet rs) throws SQLException {
    Cricketer cricketer = new Cricketer();
    cricketer.setCricketerId(rs.getInt("Cricketer_id"));
    cricketer.setCricketerName(rs.getString("crickter_name"));
    cricketer.setAge(rs.getInt("age"));
    cricketer.setNationality(rs.getString("nationality"));
    cricketer.setExperience(rs.getInt("experience"));
    cricketer.setRole(rs.getString("role"));
    cricketer.setTotalRuns(rs.getInt("total_runs"));
    cricketer.setTotalWickets(rs.getInt("total_wickets"));
    cricketer.setTeamId(rs.getInt("team_id"));
    return cricketer;
}


}
