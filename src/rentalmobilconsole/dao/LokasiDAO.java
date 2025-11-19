/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Lokasi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class LokasiDAO implements IDAO<Lokasi> {
    
    @Override
    public List<Lokasi> getAll() {
        List<Lokasi> lokasiList = new ArrayList<>();
        String sql = "SELECT * FROM lokasi";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Lokasi lokasi = new Lokasi(
                    rs.getInt("id_lokasi"),
                    rs.getString("alamat_ambil"),
                    rs.getString("alamat_kembali"),
                    rs.getString("kota"),
                    rs.getString("kode_pos"),
                    rs.getBoolean("is_active")
                );
                lokasiList.add(lokasi);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lokasiList;
    }
    
    @Override
    public Lokasi findById(int id) {
        Lokasi lokasi = null;
        String sql = "SELECT * FROM lokasi WHERE id_lokasi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                lokasi = new Lokasi(
                    rs.getInt("id_lokasi"),
                    rs.getString("alamat_ambil"),
                    rs.getString("alamat_kembali"),
                    rs.getString("kota"),
                    rs.getString("kode_pos"),
                    rs.getBoolean("is_active")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lokasi;
    }
    
    @Override
    public void insert(Lokasi lokasi) {
        String sql = "INSERT INTO lokasi (alamat_ambil, alamat_kembali, kota, kode_pos, is_active) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, lokasi.getAlamatAmbil());
            pstmt.setString(2, lokasi.getAlamatKembali());
            pstmt.setString(3, lokasi.getKota());
            pstmt.setString(4, lokasi.getKodePos());
            pstmt.setBoolean(5, lokasi.isActive());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Lokasi lokasi) {
        String sql = "UPDATE lokasi SET alamat_ambil = ?, alamat_kembali = ?, kota = ?, kode_pos = ?, is_active = ? WHERE id_lokasi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, lokasi.getAlamatAmbil());
            pstmt.setString(2, lokasi.getAlamatKembali());
            pstmt.setString(3, lokasi.getKota());
            pstmt.setString(4, lokasi.getKodePos());
            pstmt.setBoolean(5, lokasi.isActive());
            pstmt.setInt(6, lokasi.getIdLokasi());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM lokasi WHERE id_lokasi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
