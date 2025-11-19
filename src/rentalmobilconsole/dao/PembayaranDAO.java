/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Pembayaran;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class PembayaranDAO implements IDAO<Pembayaran> {

    @Override
    public List<Pembayaran> getAll() {
        List<Pembayaran> pembayaranList = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Pembayaran pembayaran = new Pembayaran(
                    rs.getInt("id_bayar"),
                    rs.getInt("id_rental"),
                    rs.getDouble("jumlah"),
                    rs.getDate("tanggal"),
                    rs.getString("metode"),
                    rs.getString("status")
                );
                pembayaranList.add(pembayaran);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pembayaranList;
    }
    
    @Override
    public Pembayaran findById(int id) {
        Pembayaran pembayaran = null;
        String sql = "SELECT * FROM pembayaran WHERE id_bayar = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                pembayaran = new Pembayaran(
                    rs.getInt("id_bayar"),
                    rs.getInt("id_rental"),
                    rs.getDouble("jumlah"),
                    rs.getDate("tanggal"),
                    rs.getString("metode"),
                    rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pembayaran;
    }
    
    @Override
    public void insert(Pembayaran pembayaran) {
        String sql = "INSERT INTO pembayaran (id_rental, jumlah, tanggal, metode, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, pembayaran.getIdRental());
            pstmt.setDouble(2, pembayaran.getJumlah());
            pstmt.setDate(3, new java.sql.Date(pembayaran.getTanggal().getTime()));
            pstmt.setString(4, pembayaran.getMetode());
            pstmt.setString(5, pembayaran.getStatus());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Pembayaran pembayaran) {
        String sql = "UPDATE pembayaran SET id_rental = ?, jumlah = ?, tanggal = ?, metode = ?, status = ? WHERE id_bayar = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, pembayaran.getIdRental());
            pstmt.setDouble(2, pembayaran.getJumlah());
            pstmt.setDate(3, new java.sql.Date(pembayaran.getTanggal().getTime()));
            pstmt.setString(4, pembayaran.getMetode());
            pstmt.setString(5, pembayaran.getStatus());
            pstmt.setInt(6, pembayaran.getIdBayar());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM pembayaran WHERE id_bayar = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Additional methods
    public Pembayaran findByRentalId(int idRental) {
        Pembayaran pembayaran = null;
        String sql = "SELECT * FROM pembayaran WHERE id_rental = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idRental);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                pembayaran = new Pembayaran(
                    rs.getInt("id_bayar"),
                    rs.getInt("id_rental"),
                    rs.getDouble("jumlah"),
                    rs.getDate("tanggal"),
                    rs.getString("metode"),
                    rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pembayaran;
    }
    
    public List<Pembayaran> getPembayaranByStatus(String status) {
        List<Pembayaran> pembayaranList = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran WHERE status = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Pembayaran pembayaran = new Pembayaran(
                    rs.getInt("id_bayar"),
                    rs.getInt("id_rental"),
                    rs.getDouble("jumlah"),
                    rs.getDate("tanggal"),
                    rs.getString("metode"),
                    rs.getString("status")
                );
                pembayaranList.add(pembayaran);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pembayaranList;
    }
    
    public List<Pembayaran> getPembayaranByBulan(int bulan, int tahun) {
        List<Pembayaran> list = new ArrayList<>();

        String sql = 
            "SELECT * FROM pembayaran " +
            "WHERE MONTH(tanggal) = ? AND YEAR(tanggal) = ?";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setInt(1, bulan);
            pst.setInt(2, tahun);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Pembayaran p = new Pembayaran();
                p.setIdBayar(rs.getInt("id_bayar"));
                p.setJumlah(rs.getDouble("jumlah"));
                p.setTanggal(rs.getDate("tanggal"));
                p.setStatus(rs.getString("status")); 
                
                list.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error getPembayaranByBulan: " + e.getMessage());
        }

        return list;
    }
}
