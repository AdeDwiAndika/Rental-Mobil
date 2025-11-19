/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Rental;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 *
 * @author Adedwi
 */
public class RentalDAO implements IDAO<Rental> {
    
    @Override
    public List<Rental> getAll() {
        List<Rental> rentalList = new ArrayList<>();
        String sql = "SELECT * FROM rental";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Rental rental = new Rental(
                    rs.getInt("id_rental"),
                    rs.getInt("id_customer"),
                    rs.getInt("id_mobil"),
                    rs.getInt("lama_hari"),
                    rs.getDouble("total"),
                    rs.getDate("tgl_mulai"),
                    rs.getDate("tgl_selesai"),
                    rs.getString("status")
                );
                rentalList.add(rental);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentalList;
    }
    
    @Override
    public Rental findById(int id) {
        Rental rental = null;
        String sql = "SELECT * FROM rental WHERE id_rental = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                rental = new Rental(
                    rs.getInt("id_rental"),
                    rs.getInt("id_customer"),
                    rs.getInt("id_mobil"),
                    rs.getInt("lama_hari"),
                    rs.getDouble("total"),
                    rs.getDate("tgl_mulai"),
                    rs.getDate("tgl_selesai"),
                    rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rental;
    }
    
    @Override
    public void insert(Rental rental) {
        String sql = "INSERT INTO rental (id_customer, id_mobil, lama_hari, total, tgl_mulai, tgl_selesai, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, rental.getIdCustomer());
            pstmt.setInt(2, rental.getIdMobil());
            pstmt.setInt(3, rental.getLamaHari());
            pstmt.setDouble(4, rental.getTotal());
            pstmt.setDate(5, new java.sql.Date(rental.getTglMulai().getTime()));
            pstmt.setDate(6, new java.sql.Date(rental.getTglSelesai().getTime()));
            pstmt.setString(7, rental.getStatus());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Rental rental) {
        String sql = "UPDATE rental SET id_customer = ?, id_mobil = ?, lama_hari = ?, total = ?, tgl_mulai = ?, tgl_selesai = ?, status = ? WHERE id_rental = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, rental.getIdCustomer());
            pstmt.setInt(2, rental.getIdMobil());
            pstmt.setInt(3, rental.getLamaHari());
            pstmt.setDouble(4, rental.getTotal());
            pstmt.setDate(5, new java.sql.Date(rental.getTglMulai().getTime()));
            pstmt.setDate(6, new java.sql.Date(rental.getTglSelesai().getTime()));
            pstmt.setString(7, rental.getStatus());
            pstmt.setInt(8, rental.getIdRental());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM rental WHERE id_rental = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Additional methods
    public List<Rental> getRentalAktif() {
        List<Rental> rentalList = new ArrayList<>();
        String sql = "SELECT * FROM rental WHERE status = 'ACTIVE'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Rental rental = new Rental(
                    rs.getInt("id_rental"),
                    rs.getInt("id_customer"),
                    rs.getInt("id_mobil"),
                    rs.getInt("lama_hari"),
                    rs.getDouble("total"),
                    rs.getDate("tgl_mulai"),
                    rs.getDate("tgl_selesai"),
                    rs.getString("status")
                );
                rentalList.add(rental);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentalList;
    }
    
    public List<Rental> getRentalByCustomer(int idCustomer) {
        List<Rental> rentalList = new ArrayList<>();
        String sql = "SELECT * FROM rental WHERE id_customer = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idCustomer);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Rental rental = new Rental(
                    rs.getInt("id_rental"),
                    rs.getInt("id_customer"),
                    rs.getInt("id_mobil"),
                    rs.getInt("lama_hari"),
                    rs.getDouble("total"),
                    rs.getDate("tgl_mulai"),
                    rs.getDate("tgl_selesai"),
                    rs.getString("status")
                );
                rentalList.add(rental);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentalList;
    }

    public String getMobilPalingPopuler() {
        String mobilPalingPopuler = "Tidak ada data rental";
        String sql = "SELECT m.merk, m.tipe, m.plat_nomor, COUNT(r.id_rental) as jumlah_rental " +
                    "FROM rental r " +
                    "JOIN mobil m ON r.id_mobil = m.id_mobil " +
                    "GROUP BY r.id_mobil, m.merk, m.tipe, m.plat_nomor " +
                    "ORDER BY jumlah_rental DESC " +
                    "LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                String merk = rs.getString("merk");
                String tipe = rs.getString("tipe");
                String platNomor = rs.getString("plat_nomor");
                int jumlahRental = rs.getInt("jumlah_rental");

                mobilPalingPopuler = merk + " " + tipe + " (" + platNomor + ") - " + 
                                   jumlahRental + "x disewa";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mobilPalingPopuler = "Error: " + e.getMessage();
        }
        return mobilPalingPopuler;
    }
    public List<Map<String, Object>> getTop5MobilPalingPopuler() {
        List<Map<String, Object>> topMobil = new ArrayList<>();
        String sql = "SELECT m.id_mobil, m.merk, m.tipe, m.plat_nomor, m.harga_sewa, " +
                    "COUNT(r.id_rental) as total_rental, " +
                    "SUM(r.total) as total_pendapatan, " +
                    "AVG(r.lama_hari) as rata_rata_hari, " +
                    "MAX(r.tgl_mulai) as terakhir_disewa " +
                    "FROM rental r " +
                    "JOIN mobil m ON r.id_mobil = m.id_mobil " +
                    "WHERE r.status IN ('ACTIVE', 'COMPLETED') " +
                    "GROUP BY r.id_mobil, m.id_mobil, m.merk, m.tipe, m.plat_nomor, m.harga_sewa " +
                    "ORDER BY total_rental DESC, total_pendapatan DESC " +
                    "LIMIT 5";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            int ranking = 1;
            while (rs.next()) {
                Map<String, Object> mobilData = new HashMap<>();
                mobilData.put("id_mobil", rs.getInt("id_mobil"));
                mobilData.put("merk", rs.getString("merk"));
                mobilData.put("tipe", rs.getString("tipe"));
                mobilData.put("plat_nomor", rs.getString("plat_nomor"));
                mobilData.put("harga_sewa", rs.getDouble("harga_sewa"));
                mobilData.put("total_rental", rs.getInt("total_rental"));
                mobilData.put("total_pendapatan", rs.getDouble("total_pendapatan"));
                mobilData.put("rata_rata_hari", rs.getDouble("rata_rata_hari"));
                mobilData.put("terakhir_disewa", rs.getDate("terakhir_disewa"));
                mobilData.put("ranking", ranking);
                mobilData.put("efisiensi", rs.getDouble("total_pendapatan") / rs.getInt("total_rental"));

                topMobil.add(mobilData);
                ranking++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return topMobil;
    }
    
}
