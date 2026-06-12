package com.parking.dao;

import com.parking.model.IncomeRecord;
import com.parking.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class IncomeDAO {
    
    public void addRecord(IncomeRecord record) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO income_records (user_id, license_plate, amount, type, category) VALUES (?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, record.getUserId());
            pstmt.setString(2, record.getLicensePlate());
            pstmt.setBigDecimal(3, record.getAmount());
            pstmt.setString(4, record.getType());
            pstmt.setString(5, record.getCategory());
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }
    
    public List<IncomeRecord> searchRecords(String startDate, String endDate, int offset, int limit) {
        List<IncomeRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM income_records WHERE 1=1 ";
            if (startDate != null && !startDate.isEmpty()) sql += " AND transaction_date >= ? ";
            if (endDate != null && !endDate.isEmpty()) sql += " AND transaction_date <= ? ";
            sql += " ORDER BY transaction_date DESC LIMIT ?, ?";
            
            pstmt = conn.prepareStatement(sql);
            int idx = 1;
            if (startDate != null && !startDate.isEmpty()) pstmt.setString(idx++, startDate + " 00:00:00");
            if (endDate != null && !endDate.isEmpty()) pstmt.setString(idx++, endDate + " 23:59:59");
            pstmt.setInt(idx++, offset);
            pstmt.setInt(idx++, limit);
            
            rs = pstmt.executeQuery();
            while (rs.next()) {
                IncomeRecord r = new IncomeRecord();
                r.setId(rs.getInt("id"));
                r.setUserId(rs.getInt("user_id"));
                r.setLicensePlate(rs.getString("license_plate"));
                r.setAmount(rs.getBigDecimal("amount"));
                r.setTransactionDate(rs.getTimestamp("transaction_date"));
                r.setType(rs.getString("type"));
                r.setCategory(rs.getString("category"));
                list.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
    
    public int countRecords(String startDate, String endDate) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM income_records WHERE 1=1 ";
            if (startDate != null && !startDate.isEmpty()) sql += " AND transaction_date >= ? ";
            if (endDate != null && !endDate.isEmpty()) sql += " AND transaction_date <= ? ";
            
            pstmt = conn.prepareStatement(sql);
            int idx = 1;
            if (startDate != null && !startDate.isEmpty()) pstmt.setString(idx++, startDate + " 00:00:00");
            if (endDate != null && !endDate.isEmpty()) pstmt.setString(idx++, endDate + " 23:59:59");
            
            rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return 0;
    }
    
    // 获取当月统计
    public Map<String, Double> getMonthlyStats() {
        Map<String, Double> stats = new HashMap<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            // 假设当前月
            String sql = "SELECT " +
                         "SUM(CASE WHEN type='RECHARGE' THEN amount ELSE 0 END) as total_income, " +
                         "SUM(CASE WHEN type='REFUND' THEN amount ELSE 0 END) as total_refund, " +
                         "SUM(CASE WHEN type='RECHARGE' AND category='MONTHLY' THEN amount ELSE 0 END) as monthly_income, " +
                         "SUM(CASE WHEN type='RECHARGE' AND category='TIMES' THEN amount ELSE 0 END) as times_income " +
                         "FROM income_records " +
                         "WHERE DATE_FORMAT(transaction_date, '%Y-%m') = DATE_FORMAT(NOW(), '%Y-%m')";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                stats.put("total_income", rs.getDouble("total_income"));
                stats.put("total_refund", rs.getDouble("total_refund"));
                stats.put("monthly_income", rs.getDouble("monthly_income"));
                stats.put("times_income", rs.getDouble("times_income"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return stats;
    }
}