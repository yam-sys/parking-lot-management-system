package com.parking.dao;

import com.parking.model.Vehicle;
import com.parking.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    public void addVehicle(Vehicle vehicle) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO vehicles (user_id, license_plate, remaining_times, expiry_date) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, vehicle.getUserId());
            pstmt.setString(2, vehicle.getLicensePlate());
            pstmt.setInt(3, vehicle.getRemainingTimes());
            pstmt.setDate(4, vehicle.getExpiryDate());
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    public boolean deleteVehicle(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM vehicles WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
        return false;
    }
    
    public boolean updateVehicle(Vehicle vehicle) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE vehicles SET license_plate=?, remaining_times=?, expiry_date=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, vehicle.getLicensePlate());
            pstmt.setInt(2, vehicle.getRemainingTimes());
            pstmt.setDate(3, vehicle.getExpiryDate());
            pstmt.setInt(4, vehicle.getId());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
        return false;
    }

    public List<Vehicle> getVehiclesByUserId(int userId) {
        List<Vehicle> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM vehicles WHERE user_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToVehicle(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
    
    public Vehicle getVehicleById(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM vehicles WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToVehicle(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return null;
    }

    private Vehicle mapResultSetToVehicle(ResultSet rs) throws SQLException {
        Vehicle v = new Vehicle();
        v.setId(rs.getInt("id"));
        v.setUserId(rs.getInt("user_id"));
        v.setLicensePlate(rs.getString("license_plate"));
        v.setRemainingTimes(rs.getInt("remaining_times"));
        v.setExpiryDate(rs.getDate("expiry_date"));
        return v;
    }
}