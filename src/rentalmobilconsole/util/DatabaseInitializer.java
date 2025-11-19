/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.util;

import rentalmobilconsole.config.DatabaseConnection;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Adedwi
 */
public class DatabaseInitializer {
    /**
     * Method untuk inisialisasi database dan data sample
     */
    public static void initializeDatabase() {
        System.out.println("Memulai inisialisasi database...");
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            
            // 1. Buat tabel jika belum ada
            createTables(conn);
            
            // 2. Insert data sample
            insertSampleData(conn);
            
            System.out.println("Inisialisasi database selesai!");
            
        } catch (SQLException e) {
            System.err.println("Error inisialisasi database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void createTables(Connection conn) throws SQLException {
        String[] createTableQueries = {
            // Tabel Kategori Mobil
            "CREATE TABLE IF NOT EXISTS kategori_mobil (" +
            "    id_kategori INT PRIMARY KEY AUTO_INCREMENT," +
            "    nama_kategori VARCHAR(50) NOT NULL," +
            "    deskripsi TEXT" +
            ")",
            
            // Tabel Mobil
            "CREATE TABLE IF NOT EXISTS mobil (" +
            "    id_mobil INT PRIMARY KEY AUTO_INCREMENT," +
            "    plat_nomor VARCHAR(15) UNIQUE NOT NULL," +
            "    merk VARCHAR(50) NOT NULL," +
            "    tipe VARCHAR(50) NOT NULL," +
            "    harga_sewa DOUBLE NOT NULL," +
            "    tersedia BOOLEAN DEFAULT TRUE," +
            "    id_kategori INT," +
            "    FOREIGN KEY (id_kategori) REFERENCES kategori_mobil(id_kategori)" +
            ")",
            
            // Tabel Customer
            "CREATE TABLE IF NOT EXISTS customer (" +
            "    id_customer INT PRIMARY KEY AUTO_INCREMENT," +
            "    nama VARCHAR(100) NOT NULL," +
            "    alamat TEXT," +
            "    no_telp VARCHAR(15)," +
            "    sim_number VARCHAR(20) UNIQUE" +
            ")",
            
            // Tabel Karyawan
            "CREATE TABLE IF NOT EXISTS karyawan (" +
            "    id_karyawan INT PRIMARY KEY AUTO_INCREMENT," +
            "    nama VARCHAR(100) NOT NULL," +
            "    alamat TEXT," +
            "    no_telp VARCHAR(15)," +
            "    posisi VARCHAR(50)" +
            ")",
            
            // Tabel Admin
            "CREATE TABLE IF NOT EXISTS admin (" +
            "    id_karyawan INT PRIMARY KEY," +
            "    username VARCHAR(50) UNIQUE NOT NULL," +
            "    password VARCHAR(100) NOT NULL," +
            "    FOREIGN KEY (id_karyawan) REFERENCES karyawan(id_karyawan)" +
            ")",
            
            // Tabel Maintenance Staff
            "CREATE TABLE IF NOT EXISTS maintenance_staff (" +
            "    id_staff INT PRIMARY KEY AUTO_INCREMENT," +
            "    id_karyawan INT," +
            "    keahlian VARCHAR(100)," +
            "    FOREIGN KEY (id_karyawan) REFERENCES karyawan(id_karyawan)" +
            ")",
            
            // Tabel Rental
            "CREATE TABLE IF NOT EXISTS rental (" +
            "    id_rental INT PRIMARY KEY AUTO_INCREMENT," +
            "    id_customer INT," +
            "    id_mobil INT," +
            "    tgl_mulai DATE NOT NULL," +
            "    tgl_selesai DATE NOT NULL," +
            "    lama_hari INT NOT NULL," +
            "    total DOUBLE NOT NULL," +
            "    status VARCHAR(20) DEFAULT 'ACTIVE'," +
            "    FOREIGN KEY (id_customer) REFERENCES customer(id_customer)," +
            "    FOREIGN KEY (id_mobil) REFERENCES mobil(id_mobil)" +
            ")",
            
            // Tabel Pembayaran
            "CREATE TABLE IF NOT EXISTS pembayaran (" +
            "    id_bayar INT PRIMARY KEY AUTO_INCREMENT," +
            "    id_rental INT," +
            "    jumlah DOUBLE NOT NULL," +
            "    tanggal DATE NOT NULL," +
            "    metode VARCHAR(50)," +
            "    status VARCHAR(20) DEFAULT 'PENDING'," +
            "    FOREIGN KEY (id_rental) REFERENCES rental(id_rental)" +
            ")",
            
            // Tabel Maintenance
            "CREATE TABLE IF NOT EXISTS maintenance (" +
            "    id_maint INT PRIMARY KEY AUTO_INCREMENT," +
            "    id_mobil INT," +
            "    id_staff INT," +
            "    tanggal DATE NOT NULL," +
            "    deskripsi TEXT," +
            "    biaya DOUBLE," +
            "    jenis VARCHAR(50)," +
            "    status VARCHAR(20) DEFAULT 'SCHEDULED'," +
            "    FOREIGN KEY (id_mobil) REFERENCES mobil(id_mobil)," +
            "    FOREIGN KEY (id_staff) REFERENCES maintenance_staff(id_staff)" +
            ")",
            
            // Tabel Asuransi
            "CREATE TABLE IF NOT EXISTS asuransi (" +
            "    id_asuransi INT PRIMARY KEY AUTO_INCREMENT," +
            "    nama_asuransi VARCHAR(100) NOT NULL," +
            "    deskripsi TEXT," +
            "    biaya DOUBLE NOT NULL," +
            "    coverage DOUBLE," +
            "    is_active BOOLEAN DEFAULT TRUE" +
            ")",
            
            // Tabel Lokasi
            "CREATE TABLE IF NOT EXISTS lokasi (" +
            "    id_lokasi INT PRIMARY KEY AUTO_INCREMENT," +
            "    alamat_ambil VARCHAR(255) NOT NULL," +
            "    alamat_kembali VARCHAR(255)," +
            "    kota VARCHAR(100)," +
            "    kode_pos VARCHAR(10)," +
            "    is_active BOOLEAN DEFAULT TRUE" +
            ")"
        };
        
        for (String query : createTableQueries) {
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(query);
                System.out.println("Tabel berhasil dibuat: " + query.substring(13, 30) + "...");
            } catch (SQLException e) {
                System.err.println("Error membuat tabel: " + e.getMessage());
            }
        }
    }
    
    private static void insertSampleData(Connection conn) throws SQLException {
        // Insert kategori mobil
        String[] insertQueries = {
            // Kategori Mobil
            "INSERT IGNORE INTO kategori_mobil (id_kategori, nama_kategori, deskripsi) VALUES " +
            "(1, 'SUV', 'Sport Utility Vehicle'), " +
            "(2, 'Sedan', 'Mobil penumpang'), " +
            "(3, 'MPV', 'Multi Purpose Vehicle'), " +
            "(4, 'Hatchback', 'Mobil kota')",
            
            // Mobil
            "INSERT IGNORE INTO mobil (id_mobil, plat_nomor, merk, tipe, harga_sewa, tersedia, id_kategori) VALUES " +
            "(1, 'B 1234 ABC', 'Toyota', 'Fortuner', 500000, true, 1), " +
            "(2, 'B 5678 DEF', 'Honda', 'Civic', 300000, true, 2), " +
            "(3, 'B 9012 GHI', 'Toyota', 'Avanza', 250000, true, 3), " +
            "(4, 'B 3456 JKL', 'Daihatsu', 'Xenia', 240000, true, 3), " +
            "(5, 'B 7890 MNO', 'Mitsubishi', 'Pajero', 600000, true, 1), " +
            "(6, 'B 2345 PQR', 'Honda', 'Jazz', 200000, true, 4)",
            
            // Customer
            "INSERT IGNORE INTO customer (id_customer, nama, alamat, no_telp, sim_number) VALUES " +
            "(1, 'Budi Santoso', 'Jl. Merdeka No. 123, Jakarta', '081234567890', '1234567890123456'), " +
            "(2, 'Siti Rahayu', 'Jl. Sudirman No. 45, Bandung', '081298765432', '6543210987654321'), " +
            "(3, 'Ahmad Wijaya', 'Jl. Thamrin No. 67, Surabaya', '081112223344', '9876543210123456')",
            
            // Karyawan - PERBAIKI: gunakan backtick untuk reserved words
            "INSERT IGNORE INTO karyawan (id_karyawan, nama, alamat, no_telp, posisi) VALUES " +
            "(1, 'Admin System', 'Jl. Office No. 1', '081000000001', 'Administrator'), " +
            "(2, 'Teknisi Joko', 'Jl. Workshop No. 5', '081000000002', 'Maintenance Staff'), " +
            "(3, 'Mekanik Sari', 'Jl. Bengkel No. 8', '081000000003', 'Maintenance Staff')",
            
            // Admin
            "INSERT IGNORE INTO admin (id_karyawan, username, password) VALUES " +
            "(1, 'admin', 'admin123')",
            
            // Maintenance Staff - PERBAIKI: hapus backtick yang tidak perlu
            "INSERT IGNORE INTO maintenance_staff (id_staff, id_karyawan, keahlian) VALUES " +
            "(1, 2, 'Engine Specialist'), " +
            "(2, 3, 'Electrical Specialist')",
            
            // Lokasi
            "INSERT IGNORE INTO lokasi (id_lokasi, alamat_ambil, alamat_kembali, kota, kode_pos, is_active) VALUES " +
            "(1, 'Jl. Rental Mobil No. 10', 'Jl. Rental Mobil No. 10', 'Jakarta', '12345', true), " +
            "(2, 'Jl. Cabang Bandung No. 20', 'Jl. Cabang Bandung No. 20', 'Bandung', '54321', true)",
            
            // Asuransi
            "INSERT IGNORE INTO asuransi (id_asuransi, nama_asuransi, deskripsi, biaya, coverage, is_active) VALUES " +
            "(1, 'Asuransi Standar', 'Cover kerusakan hingga Rp 5.000.000', 50000, 5000000, true), " +
            "(2, 'Asuransi Premium', 'Cover kerusakan hingga Rp 10.000.000', 100000, 10000000, true)"
        };
        
        for (String query : insertQueries) {
            try (Statement stmt = conn.createStatement()) {
                int rowsAffected = stmt.executeUpdate(query);
                if (rowsAffected > 0) {
                    System.out.println("✅ Data sample: " + getTableNameFromInsert(query));
                }
            } catch (SQLException e) {
                System.err.println("❌ Error inserting into " + getTableNameFromInsert(query) + ": " + e.getMessage());
                System.err.println("Query: " + query); // Debug: tampilkan query yang error
            }
        }
    }
    
    private static String getTableNameFromInsert(String query) {
        if (query.contains("kategori_mobil")) return "kategori_mobil";
        if (query.contains("mobil")) return "mobil";
        if (query.contains("customer")) return "customer";
        if (query.contains("karyawan")) return "karyawan";
        if (query.contains("admin")) return "admin";
        if (query.contains("maintenance_staff")) return "maintenance_staff";
        if (query.contains("lokasi")) return "lokasi";
        if (query.contains("asuransi")) return "asuransi";
        return "data";
    }
    
    /**
     * Method untuk reset database (hati-hati!)
     */
    public static void resetDatabase() {
        int confirm = JOptionPane.showConfirmDialog(null, 
            "Apakah Anda yakin ingin mereset database?\nSemua data akan dihapus!", 
            "Konfirmasi Reset Database", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection();
                 Statement stmt = conn.createStatement()) {
                
                // Hapus semua tabel (dalam urutan yang benar untuk menghindari constraint violation)
                String[] dropTables = {
                    "DROP TABLE IF EXISTS pembayaran",
                    "DROP TABLE IF EXISTS maintenance",
                    "DROP TABLE IF EXISTS rental",
                    "DROP TABLE IF EXISTS admin",
                    "DROP TABLE IF EXISTS maintenance_staff",
                    "DROP TABLE IF EXISTS karyawan",
                    "DROP TABLE IF EXISTS customer",
                    "DROP TABLE IF EXISTS mobil",
                    "DROP TABLE IF EXISTS asuransi",
                    "DROP TABLE IF EXISTS lokasi",
                    "DROP TABLE IF EXISTS kategori_mobil"
                };
                
                for (String query : dropTables) {
                    stmt.executeUpdate(query);
                }
                
                JOptionPane.showMessageDialog(null, 
                    "Database berhasil direset!\nSekarang jalankan aplikasi kembali untuk inisialisasi.",
                    "Reset Berhasil", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, 
                    "Error reset database: " + e.getMessage(),
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    
}
