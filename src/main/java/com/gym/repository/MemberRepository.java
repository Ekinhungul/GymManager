package com.gym.repository;

import com.gym.model.Member;
import com.gym.model.MemberDetail;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberRepository extends BaseRepository implements CrudRepository<Member> {

    @Override
    public void save(Member member) throws SQLException {
        String sql = "INSERT INTO members (name, phone, package_id, trainer_id, start_date) VALUES (?, ?, ?, ?, ?)";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, member.getName());
        stmt.setString(2, member.getPhone());
        stmt.setInt(3, member.getPackageId());
        stmt.setInt(4, member.getTrainerId());
        stmt.setString(5, member.getStartDate());
        stmt.executeUpdate();
        close(conn, stmt);
    }

    @Override
    public List<Member> findAll() throws SQLException {
        String sql = "SELECT * FROM members";
        List<Member> list = new ArrayList<>();
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Member member = new Member();
            member.setId(rs.getInt("id"));
            member.setName(rs.getString("name"));
            member.setPhone(rs.getString("phone"));
            member.setPackageId(rs.getInt("package_id"));
            member.setTrainerId(rs.getInt("trainer_id"));
            member.setStartDate(rs.getString("start_date"));
            list.add(member);
        }
        close(conn, stmt, rs);
        return list;
    }

    @Override
    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM members WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        close(conn, stmt);
    }

    public Member findById(int id) throws SQLException {
        String sql = "SELECT * FROM members WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        Member member = null;
        if (rs.next()) {
            member = new Member();
            member.setId(rs.getInt("id"));
            member.setName(rs.getString("name"));
            member.setPhone(rs.getString("phone"));
            member.setPackageId(rs.getInt("package_id"));
            member.setTrainerId(rs.getInt("trainer_id"));
            member.setStartDate(rs.getString("start_date"));
        }
        close(conn, stmt, rs);
        return member;
    }

    public List<Member> findByName(String name) throws SQLException {
        String sql = "SELECT * FROM members WHERE name LIKE ?";
        List<Member> list = new ArrayList<>();
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, "%" + name + "%");
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Member member = new Member();
            member.setId(rs.getInt("id"));
            member.setName(rs.getString("name"));
            member.setPhone(rs.getString("phone"));
            member.setPackageId(rs.getInt("package_id"));
            member.setTrainerId(rs.getInt("trainer_id"));
            member.setStartDate(rs.getString("start_date"));
            list.add(member);
        }
        close(conn, stmt, rs);
        return list;
    }

    public void update(Member member) throws SQLException {
        String sql = "UPDATE members SET name = ?, phone = ?, package_id = ?, trainer_id = ?, start_date = ? WHERE id = ?";
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, member.getName());
        stmt.setString(2, member.getPhone());
        stmt.setInt(3, member.getPackageId());
        stmt.setInt(4, member.getTrainerId());
        stmt.setString(5, member.getStartDate());
        stmt.setInt(6, member.getId());
        stmt.executeUpdate();
        close(conn, stmt);
    }

    public List<MemberDetail> findAllWithDetails() throws SQLException {
        String sql = "SELECT m.id, m.name, m.phone, m.start_date, " +
                     "p.name AS package_name, p.duration_days, t.name AS trainer_name " +
                     "FROM members m " +
                     "JOIN packages p ON m.package_id = p.id " +
                     "JOIN trainers t ON m.trainer_id = t.id";
        List<MemberDetail> list = new ArrayList<>();
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            MemberDetail detail = new MemberDetail();
            detail.setId(rs.getInt("id"));
            detail.setName(rs.getString("name"));
            detail.setPhone(rs.getString("phone"));
            detail.setPackageName(rs.getString("package_name"));
            detail.setDurationDays(rs.getInt("duration_days"));
            detail.setTrainerName(rs.getString("trainer_name"));
            detail.setStartDate(rs.getString("start_date"));
            list.add(detail);
        }
        close(conn, stmt, rs);
        return list;
    }

    public int countMembers() throws SQLException {
        String sql = "SELECT COUNT(*) FROM members";
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        int count = 0;
        if (rs.next()) {
            count = rs.getInt(1);
        }
        close(conn, stmt, rs);
        return count;
    }
}
