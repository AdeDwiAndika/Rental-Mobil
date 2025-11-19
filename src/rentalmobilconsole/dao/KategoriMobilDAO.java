/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole
       .model.KategoriMobil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class KategoriMobilDAO implements IDAO<KategoriMobil> {

    
    @Override
    public List<KategoriMobil> getAll() {
        List<KategoriMobil> kategoriList = new ArrayList<>();
        String sql = "SELECT * FROM kategori_mobil";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                KategoriMobil kategori = new KategoriMobil(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("deskripsi")
                );
                kategoriList.add(kategori);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kategoriList;
    }
    
    @Override
    public KategoriMobil findById(int id) {
        KategoriMobil kategori = null;
        String sql = "SELECT * FROM kategori_mobil WHERE id_kategori = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                kategori = new KategoriMobil(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("deskripsi")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kategori;
    }
    
    @Override
    public void insert(KategoriMobil kategori) {
        String sql = "INSERT INTO kategori_mobil (nama_kategori, deskripsi) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, kategori.getNamaKategori());
            pstmt.setString(2, kategori.getDeskripsi());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(KategoriMobil kategori) {
        String sql = "UPDATE kategori_mobil SET nama_kategori = ?, deskripsi = ? WHERE id_kategori = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, kategori.getNamaKategori());
            pstmt.setString(2, kategori.getDeskripsi());
            pstmt.setInt(3, kategori.getIdKategori());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM kategori_mobil WHERE id_kategori = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
