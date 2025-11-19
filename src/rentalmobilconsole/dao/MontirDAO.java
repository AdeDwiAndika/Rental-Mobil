/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Montir;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class MontirDAO implements IDAO<Montir> {
    
    @Override
    public List<Montir> getAll() {
        List<Montir> staffList = new ArrayList<>();
        String sql = "SELECT ms.*, k.nama, k.alamat, k.no_telp, k.posisi " +
                    "FROM maintenance_staff ms JOIN karyawan k ON ms.id_karyawan = k.id_karyawan";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Montir staff = new Montir(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_telp"),
                    rs.getString("posisi"),
                    rs.getInt("id_staff"),
                    rs.getString("keahlian")
                );
                staffList.add(staff);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staffList;
    }
    
    @Override
    public Montir findById(int id) {
        Montir staff = null;
        String sql = "SELECT ms.*, k.nama, k.alamat, k.no_telp, k.posisi " +
                    "FROM maintenance_staff ms JOIN karyawan k ON ms.id_karyawan = k.id_karyawan " +
                    "WHERE ms.id_staff = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                staff = new Montir(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_telp"),
                    rs.getString("posisi"),
                    rs.getInt("id_staff"),
                    rs.getString("keahlian")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staff;
    }
    
    @Override
    public void insert(Montir staff) {
        String sqlKaryawan = "INSERT INTO karyawan (nama, alamat, no_telp, posisi) VALUES (?, ?, ?, ?)";
        String sqlStaff = "INSERT INTO maintenance_staff (id_karyawan, keahlian) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Insert karyawan first
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan, Statement.RETURN_GENERATED_KEYS)) {
                pstmtKaryawan.setString(1, staff.getNama());
                pstmtKaryawan.setString(2, staff.getAlamat());
                pstmtKaryawan.setString(3, staff.getNoTelp());
                pstmtKaryawan.setString(4, staff.getPosisi());
                pstmtKaryawan.executeUpdate();
                
                // Get generated karyawan ID
                ResultSet rs = pstmtKaryawan.getGeneratedKeys();
                if (rs.next()) {
                    int karyawanId = rs.getInt(1);
                    
                    // Then insert into maintenance_staff
                    try (PreparedStatement pstmtStaff = conn.prepareStatement(sqlStaff)) {
                        pstmtStaff.setInt(1, karyawanId);
                        pstmtStaff.setString(2, staff.getKeahlian());
                        pstmtStaff.executeUpdate();
                    }
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Montir staff) {
        String sqlKaryawan = "UPDATE karyawan SET nama = ?, alamat = ?, no_telp = ?, posisi = ? WHERE id_karyawan = ?";
        String sqlStaff = "UPDATE maintenance_staff SET keahlian = ? WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Update karyawan
            try (PreparedStatement pstmtKaryawan = conn.prepareStatement(sqlKaryawan)) {
                pstmtKaryawan.setString(1, staff.getNama());
                pstmtKaryawan.setString(2, staff.getAlamat());
                pstmtKaryawan.setString(3, staff.getNoTelp());
                pstmtKaryawan.setString(4, staff.getPosisi());
                pstmtKaryawan.setInt(5, staff.getIdKaryawan());
                pstmtKaryawan.executeUpdate();
            }
            
            // Update maintenance_staff
            try (PreparedStatement pstmtStaff = conn.prepareStatement(sqlStaff)) {
                pstmtStaff.setString(1, staff.getKeahlian());
                pstmtStaff.setInt(2, staff.getIdKaryawan());
                pstmtStaff.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sqlStaff = "DELETE FROM maintenance_staff WHERE id_staff = ?";
        String sqlKaryawan = "DELETE FROM karyawan WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Delete from maintenance_staff first
            try (PreparedStatement pstmtStaff = conn.prepareStatement(sqlStaff)) {
                pstmtStaff.setInt(1, id);
                pstmtStaff.executeUpdate();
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
