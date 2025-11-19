/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Maintenance;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class MaintenanceDAO implements IDAO<Maintenance> {
    
    @Override
    public List<Maintenance> getAll() {
        List<Maintenance> maintenanceList = new ArrayList<>();
        String sql = "SELECT * FROM maintenance";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Maintenance maintenance = new Maintenance(
                    rs.getInt("id_maint"),
                    rs.getInt("id_mobil"),
                    rs.getInt("id_staff"),
                    rs.getDate("tanggal"),
                    rs.getString("deskripsi"),
                    rs.getDouble("biaya"),
                    rs.getString("jenis"),
                    rs.getString("status")
                );
                maintenanceList.add(maintenance);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maintenanceList;
    }
    
    @Override
    public Maintenance findById(int id) {
        Maintenance maintenance = null;
        String sql = "SELECT * FROM maintenance WHERE id_maint = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                maintenance = new Maintenance(
                    rs.getInt("id_maint"),
                    rs.getInt("id_mobil"),
                    rs.getInt("id_staff"),
                    rs.getDate("tanggal"),
                    rs.getString("deskripsi"),
                    rs.getDouble("biaya"),
                    rs.getString("jenis"),
                    rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maintenance;
    }
    
    @Override
    public void insert(Maintenance maintenance) {
        // Jika id_staff = 0 atau tidak ada staff, set NULL
        String sql = "INSERT INTO maintenance (id_mobil, id_staff, tanggal, deskripsi, biaya, jenis, status) VALUES (?, NULLIF(?, 0), ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maintenance.getIdMobil());
            
            // Handle id_staff - jika 0, akan jadi NULL
            if (maintenance.getIdStaff() > 0) {
                pstmt.setInt(2, maintenance.getIdStaff());
            } else {
                pstmt.setNull(2, java.sql.Types.INTEGER);
            }
            
            pstmt.setDate(3, new java.sql.Date(maintenance.getTanggal().getTime()));
            pstmt.setString(4, maintenance.getDeskripsi());
            pstmt.setDouble(5, maintenance.getBiaya());
            pstmt.setString(6, maintenance.getJenis());
            pstmt.setString(7, maintenance.getStatus());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error inserting maintenance: " + e.getMessage());
        }
    }
    
    @Override
    public void update(Maintenance maintenance) {
        String sql = "UPDATE maintenance SET id_mobil = ?, id_staff = ?, tanggal = ?, deskripsi = ?, biaya = ?, jenis = ?, status = ? WHERE id_maint = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maintenance.getIdMobil());
            pstmt.setInt(2, maintenance.getIdStaff());
            pstmt.setDate(3, new java.sql.Date(maintenance.getTanggal().getTime()));
            pstmt.setString(4, maintenance.getDeskripsi());
            pstmt.setDouble(5, maintenance.getBiaya());
            pstmt.setString(6, maintenance.getJenis());
            pstmt.setString(7, maintenance.getStatus());
            pstmt.setInt(8, maintenance.getIdMaint());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM maintenance WHERE id_maint = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Additional methods
    public List<Maintenance> getMaintenanceByMobil(int idMobil) {
        List<Maintenance> maintenanceList = new ArrayList<>();
        String sql = "SELECT * FROM maintenance WHERE id_mobil = ? ORDER BY tanggal DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idMobil);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Maintenance maintenance = new Maintenance(
                    rs.getInt("id_maint"),
                    rs.getInt("id_mobil"),
                    rs.getInt("id_staff"),
                    rs.getDate("tanggal"),
                    rs.getString("deskripsi"),
                    rs.getDouble("biaya"),
                    rs.getString("jenis"),
                    rs.getString("status")
                );
                maintenanceList.add(maintenance);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maintenanceList;
    }
    
    public List<Maintenance> getMaintenanceScheduled() {
        List<Maintenance> maintenanceList = new ArrayList<>();
        String sql = "SELECT * FROM maintenance WHERE status = 'SCHEDULED'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Maintenance maintenance = new Maintenance(
                    rs.getInt("id_maint"),
                    rs.getInt("id_mobil"),
                    rs.getInt("id_staff"),
                    rs.getDate("tanggal"),
                    rs.getString("deskripsi"),
                    rs.getDouble("biaya"),
                    rs.getString("jenis"),
                    rs.getString("status")
                );
                maintenanceList.add(maintenance);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maintenanceList;
    }
}
