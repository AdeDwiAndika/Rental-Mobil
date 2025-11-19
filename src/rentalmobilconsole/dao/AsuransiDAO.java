/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.dao;

import rentalmobilconsole.config.DatabaseConnection;
import rentalmobilconsole.model.Asuransi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adedwi
 */
public class AsuransiDAO implements IDAO<Asuransi> {
    
    @Override
    public List<Asuransi> getAll() {
        List<Asuransi> asuransiList = new ArrayList<>();
        String sql = "SELECT * FROM asuransi";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Asuransi asuransi = new Asuransi(
                    rs.getInt("id_asuransi"),
                    rs.getString("nama_asuransi"),
                    rs.getString("deskripsi"),
                    rs.getDouble("biaya"),
                    rs.getDouble("coverage"),
                    rs.getBoolean("is_active")
                );
                asuransiList.add(asuransi);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return asuransiList;
    }
    
    @Override
    public Asuransi findById(int id) {
        Asuransi asuransi = null;
        String sql = "SELECT * FROM asuransi WHERE id_asuransi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                asuransi = new Asuransi(
                    rs.getInt("id_asuransi"),
                    rs.getString("nama_asuransi"),
                    rs.getString("deskripsi"),
                    rs.getDouble("biaya"),
                    rs.getDouble("coverage"),
                    rs.getBoolean("is_active")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return asuransi;
    }
    
    @Override
    public void insert(Asuransi asuransi) {
        String sql = "INSERT INTO asuransi (nama_asuransi, deskripsi, biaya, coverage, is_active) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, asuransi.getNamaAsuransi());
            pstmt.setString(2, asuransi.getDeskripsi());
            pstmt.setDouble(3, asuransi.getBiaya());
            pstmt.setDouble(4, asuransi.getCoverage());
            pstmt.setBoolean(5, asuransi.isActive());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Asuransi asuransi) {
        String sql = "UPDATE asuransi SET nama_asuransi = ?, deskripsi = ?, biaya = ?, coverage = ?, is_active = ? WHERE id_asuransi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, asuransi.getNamaAsuransi());
            pstmt.setString(2, asuransi.getDeskripsi());
            pstmt.setDouble(3, asuransi.getBiaya());
            pstmt.setDouble(4, asuransi.getCoverage());
            pstmt.setBoolean(5, asuransi.isActive());
            pstmt.setInt(6, asuransi.getIdAsuransi());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM asuransi WHERE id_asuransi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
