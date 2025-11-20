package com.vehicle.dao;

import java.sql.*;
import java.util.*;
import com.vehicle.model.VehicleService;

public class ServiceDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
    private static final String USER = "root";
    private static final String PASS = "root";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // CREATE
    public void addService(VehicleService s) {
        String sql = "INSERT INTO vehicle_service(date, mileage, cost, notes) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getDate());
            ps.setInt(2, s.getMileage());
            ps.setDouble(3, s.getCost());
            ps.setString(4, s.getNotes());
            ps.executeUpdate();
            System.out.println("✅ Record added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<VehicleService> getAllServices() {
        List<VehicleService> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicle_service";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                VehicleService s = new VehicleService();
                s.setId(rs.getInt("id"));
                s.setDate(rs.getString("date"));
                s.setMileage(rs.getInt("mileage"));
                s.setCost(rs.getDouble("cost"));
                s.setNotes(rs.getString("notes"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // READ by ID
    public VehicleService getServiceById(int id) {
        VehicleService s = null;
        String sql = "SELECT * FROM vehicle_service WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s = new VehicleService();
                s.setId(rs.getInt("id"));
                s.setDate(rs.getString("date"));
                s.setMileage(rs.getInt("mileage"));
                s.setCost(rs.getDouble("cost"));
                s.setNotes(rs.getString("notes"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
    }

    // UPDATE
    public void updateService(VehicleService s) {
        String sql = "UPDATE vehicle_service SET date=?, mileage=?, cost=?, notes=? WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getDate());
            ps.setInt(2, s.getMileage());
            ps.setDouble(3, s.getCost());
            ps.setString(4, s.getNotes());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
            System.out.println("✅ Record updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteService(int id) {
        String sql = "DELETE FROM vehicle_service WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Record deleted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
