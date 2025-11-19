/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Karyawan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Adedwi
 */
public class KaryawanDAO implements IDAO<Karyawan>{
    @Override
    public List<Karyawan> getAll(){
        List<Karyawan> karyawans = new ArrayList<>();
        
        String sql = "SELECT * FROM karyawan";
        
        try (Connection conn = DatabaseConnection.getConnection(); 
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Karyawan karyawan = new Karyawan(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_telp"),
                    rs.getString("posisi")
                );
                karyawans.add(karyawan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return karyawans;
    }
    
    @Override
    public Karyawan findById(int id) {
        Karyawan karyawan = null;
        String sql = "SELECT * FROM karyawan WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                karyawan = new Karyawan(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_telp"),
                    rs.getString("posisi")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return karyawan;
    }
    
    @Override
    public void insert(Karyawan karyawan) {
        String sql = "INSERT INTO karyawan (nama, alamat, no_telp, posisi) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, karyawan.getNama());
            pstmt.setString(2, karyawan.getAlamat());
            pstmt.setString(3, karyawan.getNoTelp());
            pstmt.setString(4, karyawan.getPosisi());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
        @Override
    public void update(Karyawan karyawan) {
        String sql = "UPDATE karyawan SET nama = ?, alamat = ?, no_telp = ?, posisi = ? WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, karyawan.getNama());
            pstmt.setString(2, karyawan.getAlamat());
            pstmt.setString(3, karyawan.getNoTelp());
            pstmt.setString(4, karyawan.getPosisi());
            pstmt.setInt(5, karyawan.getIdKaryawan());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM karyawan WHERE id_karyawan = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
