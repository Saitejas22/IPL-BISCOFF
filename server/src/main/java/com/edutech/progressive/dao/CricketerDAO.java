package com.edutech.progressive.dao;

import com.edutech.progressive.entity.Cricketer;

import java.sql.SQLDataException;
import java.sql.SQLException;
import java.util.List;

public interface CricketerDAO {
    int addCricketer(Cricketer cricketer)throws SQLException,SQLDataException;
    Cricketer getCricketerById(int cricketerId)throws SQLException;
    void updateCricketer (Cricketer cricketer)throws SQLException;
    void deleteCricketer (int cricketerId)throws SQLException;
    List<Cricketer> getAllCricketers()throws SQLException;
}