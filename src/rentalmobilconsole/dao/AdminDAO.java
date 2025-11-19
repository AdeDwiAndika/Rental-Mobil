/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Admin;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class AdminDAO implements IDAO<Admin> {    
    public boolean login(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // Jika ada hasil, login berhasil
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<Admin> getAll() {
        List<Admin> adminList = new ArrayList<>();
        String sql = "SELECT a.*, k.nama, k.alamat, k.no_telp, k.posisi " +
                    "FROM admin a JOIN karyawan k ON a.id_karyawan = k.id_karyawan";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Admin admin = new Admin(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_telp"),
                    rs.getString("posisi"),
                    rs.getString("username"),
                    rs.getString("password")
                );
                adminList.add(admin);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return adminList;
    }
    
    @Override
    public Admin findById(int id) {
        Admin admin = null;
        String sql = "SELECT a.*, k.nama, k.alamat, k.no_telp, k.posisi " +
                    "FROM admin a JOIN karyawan k ON a.id_karyawan = k.id_karyawan " +
                    "WHERE a.id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                admin = new Admin(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_telp"),
                    rs.getString("posisi"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return admin;
    }
    
    @Override
    public void insert(Admin admin) {
        // First insert into karyawan
        String sqlKaryawan = "INSERT INTO karyawan (nama, alamat, no_telp, posisi) VALUES (?, ?, ?, ?)";
        String sqlAdmin = "INSERT INTO admin (id_karyawan, username, password) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Insert karyawan first
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan, Statement.RETURN_GENERATED_KEYS)) {
                pstmtKaryawan.setString(1, admin.getNama());
                pstmtKaryawan.setString(2, admin.getAlamat());
                pstmtKaryawan.setString(3, admin.getNoTelp());
                pstmtKaryawan.setString(4, admin.getPosisi());
                pstmtKaryawan.executeUpdate();
                
                // Get generated karyawan ID
                ResultSet rs = pstmtKaryawan.getGeneratedKeys();
                if (rs.next()) {
                    int karyawanId = rs.getInt(1);
                    
                    // Then insert into admin
                    try (PreparedStatement pstmtAdmin = conn.prepareStatement(sqlAdmin)) {
                        pstmtAdmin.setInt(1, karyawanId);
                        pstmtAdmin.setString(2, admin.getUsername());
                        pstmtAdmin.setString(3, admin.getPassword());
                        pstmtAdmin.executeUpdate();
                    }
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Admin admin) {
        String sqlKaryawan = "UPDATE karyawan SET nama = ?, alamat = ?, no_telp = ?, posisi = ? WHERE id_karyawan = ?";
        String sqlAdmin = "UPDATE admin SET username = ?, password = ? WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Update karyawan
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan)) {
                pstmtKaryawan.setString(1, admin.getNama());
                pstmtKaryawan.setString(2, admin.getAlamat());
                pstmtKaryawan.setString(3, admin.getNoTelp());
                pstmtKaryawan.setString(4, admin.getPosisi());
                pstmtKaryawan.setInt(5, admin.getIdKaryawan());
                pstmtKaryawan.executeUpdate();
            }
            
            // Update admin
            try (PreparedStatement pstmtAdmin = conn.prepareStatement(sqlAdmin)) {
                pstmtAdmin.setString(1, admin.getUsername());
                pstmtAdmin.setString(2, admin.getPassword());
                pstmtAdmin.setInt(3, admin.getIdKaryawan());
                pstmtAdmin.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sqlAdmin = "DELETE FROM admin WHERE id_karyawan = ?";
        String sqlKaryawan = "DELETE FROM karyawan WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Delete from admin first
            try (PreparedStatement pstmtAdmin = conn.prepareStatement(sqlAdmin)) {
                pstmtAdmin.setInt(1, id);
                pstmtAdmin.executeUpdate();
            }
            
            // Then delete from karyawan
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan)) {
                pstmtKaryawan.setInt(1, id);
                pstmtKaryawan.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
