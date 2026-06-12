package com.parking.dao;

import com.parking.model.User;
import com.parking.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    
    public User login(String username, String password) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return null;
    }

    public int register(User user) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO users (username, password, phone, card_type) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4, user.getCardType());
            pstmt.executeUpdate();
            
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return -1;
    }
    
    public boolean updateUser(User user) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE users SET username=?, password=?, phone=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getPhone());
            pstmt.setInt(4, user.getId());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
        return false;
    }

    public List<User> searchUsers(String keyword, int offset, int limit) {
        List<User> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            // 简单实现：同时搜索用户名和手机号
            String sql = "SELECT DISTINCT u.* FROM users u LEFT JOIN vehicles v ON u.id = v.user_id " +
                         "WHERE u.username LIKE ? OR u.phone LIKE ? OR v.license_plate LIKE ? " +
                         "ORDER BY u.register_date DESC LIMIT ?, ?";
            pstmt = conn.prepareStatement(sql);
            String k = "%" + (keyword == null ? "" : keyword) + "%";
            pstmt.setString(1, k);
            pstmt.setString(2, k);
            pstmt.setString(3, k);
            pstmt.setInt(4, offset);
            pstmt.setInt(5, limit);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToUser(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
    
    public int countUsers(String keyword) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(DISTINCT u.id) FROM users u LEFT JOIN vehicles v ON u.id = v.user_id " +
                         "WHERE u.username LIKE ? OR u.phone LIKE ? OR v.license_plate LIKE ?";
            pstmt = conn.prepareStatement(sql);
            String k = "%" + (keyword == null ? "" : keyword) + "%";
            pstmt.setString(1, k);
            pstmt.setString(2, k);
            pstmt.setString(3, k);
            rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return 0;
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setPhone(rs.getString("phone"));
        user.setCardType(rs.getString("card_type"));
        user.setRegisterDate(rs.getTimestamp("register_date"));
        return user;
    }
}