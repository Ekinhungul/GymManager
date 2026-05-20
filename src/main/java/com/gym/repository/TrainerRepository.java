package com.gym.repository;

import com.gym.model.Trainer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainerRepository extends BaseRepository implements CrudRepository<Trainer> {

    @Override
    public void save(Trainer trainer) throws SQLException {
        String sql = "INSERT INTO trainers (name, phone, specialty) VALUES (?, ?, ?)";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, trainer.getName());
        stmt.setString(2, trainer.getPhone());
        stmt.setString(3, trainer.getSpecialty());
        stmt.executeUpdate();
        close(conn, stmt);
    }

    @Override
    public List<Trainer> findAll() throws SQLException {
        String sql = "SELECT * FROM trainers";
        List<Trainer> list = new ArrayList<>();
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Trainer trainer = new Trainer();
            trainer.setId(rs.getInt("id"));
            trainer.setName(rs.getString("name"));
            trainer.setPhone(rs.getString("phone"));
            trainer.setSpecialty(rs.getString("specialty"));
            list.add(trainer);
        }
        close(conn, stmt, rs);
        return list;
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM trainers WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        close(conn, stmt);
    }

    public Trainer findById(int id) throws SQLException {
        String sql = "SELECT * FROM trainers WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        Trainer trainer = null;
        if (rs.next()) {
            trainer = new Trainer();
            trainer.setId(rs.getInt("id"));
            trainer.setName(rs.getString("name"));
            trainer.setPhone(rs.getString("phone"));
            trainer.setSpecialty(rs.getString("specialty"));
        }
        close(conn, stmt, rs);
        return trainer;
    }

    public void update(Trainer trainer) throws SQLException {
        String sql = "UPDATE trainers SET name = ?, phone = ?, specialty = ? WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, trainer.getName());
        stmt.setString(2, trainer.getPhone());
        stmt.setString(3, trainer.getSpecialty());
        stmt.setInt(4, trainer.getId());
        stmt.executeUpdate();
        close(conn, stmt);
    }
}
