/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Mobil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class MobilDAO implements IDAO<Mobil>{
    
    @Override
    public List<Mobil> getAll() {
        List<Mobil> mobilList = new ArrayList<>();
        // JOIN dengan tabel kategori untuk ambil nama kategori
        String sql = "SELECT m.*, km.nama_kategori " +
                    "FROM mobil m " +
                    "LEFT JOIN kategori_mobil km ON m.id_kategori = km.id_kategori";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Mobil mobil = new Mobil(
                    rs.getInt("id_mobil"),
                    rs.getString("plat_nomor"),
                    rs.getString("merk"),
                    rs.getString("tipe"),
                    rs.getDouble("harga_sewa"),
                    rs.getBoolean("tersedia"),
                    rs.getInt("id_kategori")
                );
                // Set nama kategori ke object mobil (tambahkan field di model)
                mobil.setNamaKategori(rs.getString("nama_kategori"));
                mobilList.add(mobil);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mobilList;
    }
    
    @Override
    public Mobil findById(int id) {
        Mobil mobil = null;
        String sql = "SELECT m.*, km.nama_kategori " +
                    "FROM mobil m " +
                    "LEFT JOIN kategori_mobil km ON m.id_kategori = km.id_kategori " +
                    "WHERE m.id_mobil = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                mobil = new Mobil(
                    rs.getInt("id_mobil"),
                    rs.getString("plat_nomor"),
                    rs.getString("merk"),
                    rs.getString("tipe"),
                    rs.getDouble("harga_sewa"),
                    rs.getBoolean("tersedia"),
                    rs.getInt("id_kategori")
                );
                mobil.setNamaKategori(rs.getString("nama_kategori"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mobil;
    }
    
    public List<Mobil> getMobilTersedia() {
        List<Mobil> mobilList = new ArrayList<>();
        String sql = "SELECT m.*, km.nama_kategori " +
                    "FROM mobil m " +
                    "LEFT JOIN kategori_mobil km ON m.id_kategori = km.id_kategori " +
                    "WHERE m.tersedia = true";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Mobil mobil = new Mobil(
                    rs.getInt("id_mobil"),
                    rs.getString("plat_nomor"),
                    rs.getString("merk"),
                    rs.getString("tipe"),
                    rs.getDouble("harga_sewa"),
                    rs.getBoolean("tersedia"),
                    rs.getInt("id_kategori")
                );
                mobil.setNamaKategori(rs.getString("nama_kategori"));
                mobilList.add(mobil);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mobilList;
    }
    
    @Override
    public void insert(Mobil mobil) {
        String sql = "INSERT INTO mobil (plat_nomor, merk, tipe, harga_sewa, tersedia, id_kategori) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, mobil.getPlatNomor());
            pstmt.setString(2, mobil.getMerk());
            pstmt.setString(3, mobil.getTipe());
            pstmt.setDouble(4, mobil.getHargaSewa());
            pstmt.setBoolean(5, mobil.isTersedia());
            pstmt.setInt(6, mobil.getIdKategori());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Mobil mobil) {
        String sql = "UPDATE mobil SET plat_nomor = ?, merk = ?, tipe = ?, harga_sewa = ?, tersedia = ?, id_kategori = ? WHERE id_mobil = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, mobil.getPlatNomor());
            pstmt.setString(2, mobil.getMerk());
            pstmt.setString(3, mobil.getTipe());
            pstmt.setDouble(4, mobil.getHargaSewa());
            pstmt.setBoolean(5, mobil.isTersedia());
            pstmt.setInt(6, mobil.getIdKategori());
            pstmt.setInt(7, mobil.getIdMobil());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM mobil WHERE id_mobil = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public Mobil findByPlatNomor(String platNomor) {
        Mobil mobil = null;
        String sql = "SELECT * FROM mobil WHERE plat_nomor = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, platNomor);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                mobil = new Mobil(
                    rs.getInt("id_mobil"),
                    rs.getString("plat_nomor"),
                    rs.getString("merk"),
                    rs.getString("tipe"),
                    rs.getDouble("harga_sewa"),
                    rs.getBoolean("tersedia"),
                    rs.getInt("id_kategori")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mobil;
    }

}
