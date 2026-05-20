package com.gym.repository;

import com.gym.model.Payment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentRepository extends BaseRepository {

    public void save(Payment payment) throws SQLException {
        String sql = "INSERT INTO payments (member_id, amount, payment_date) VALUES (?, ?, ?)";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, payment.getMemberId());
        stmt.setDouble(2, payment.getAmount());
        stmt.setString(3, payment.getPaymentDate());
        stmt.executeUpdate();
        close(conn, stmt);
    }

    public List<Payment> findAll() throws SQLException {
        String sql = "SELECT * FROM payments";
        List<Payment> list = new ArrayList<>();
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Payment payment = new Payment();
            payment.setId(rs.getInt("id"));
            payment.setMemberId(rs.getInt("member_id"));
            payment.setAmount(rs.getDouble("amount"));
            payment.setPaymentDate(rs.getString("payment_date"));
            list.add(payment);
        }
        close(conn, stmt, rs);
        return list;
    }

    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM payments WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        close(conn, stmt);
    }

    public double getTotalIncome() throws SQLException {
        String sql = "SELECT SUM(amount) FROM payments";
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        double total = 0;
        if (rs.next()) {
            total = rs.getDouble(1);
        }
        close(conn, stmt, rs);
        return total;
    }
}
