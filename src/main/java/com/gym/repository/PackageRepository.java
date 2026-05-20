package com.gym.repository;

import com.gym.model.Package;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PackageRepository extends BaseRepository implements CrudRepository<Package> {

    @Override
    public void save(Package pkg) throws SQLException {
        String sql = "INSERT INTO packages (name, duration_days, price) VALUES (?, ?, ?)";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, pkg.getName());
        stmt.setInt(2, pkg.getDurationDays());
        stmt.setDouble(3, pkg.getPrice());
        stmt.executeUpdate();
        close(conn, stmt);
    }

    @Override
    public List<Package> findAll() throws SQLException {
        String sql = "SELECT * FROM packages";
        List<Package> list = new ArrayList<>();
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Package pkg = new Package();
            pkg.setId(rs.getInt("id"));
            pkg.setName(rs.getString("name"));
            pkg.setDurationDays(rs.getInt("duration_days"));
            pkg.setPrice(rs.getDouble("price"));
            list.add(pkg);
        }
        close(conn, stmt, rs);
        return list;
    }

    public Package findById(int id) throws SQLException {
        String sql = "SELECT * FROM packages WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        Package pkg = null;
        if (rs.next()) {
            pkg = new Package();
            pkg.setId(rs.getInt("id"));
            pkg.setName(rs.getString("name"));
            pkg.setDurationDays(rs.getInt("duration_days"));
            pkg.setPrice(rs.getDouble("price"));
        }
        close(conn, stmt, rs);
        return pkg;
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM packages WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        close(conn, stmt);
    }
}
