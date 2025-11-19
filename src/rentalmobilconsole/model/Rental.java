/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

import java.util.Date;

/**
 *
 * @author Adedwi
 */
public class Rental {
    private int idRental;
    private int idCustomer;
    private int idMobil;
    private int lamaHari;
    private double total;
    private Date tglMulai;
    private Date tglSelesai;
    private String status;
    private int idAsuransi;
    private int idLokasiAmbil;
    private int idLokasiKembali;
    
    // Constructor
    public Rental() {
        this.status = "ACTIVE";
        this.tglMulai = new Date(); // Default tanggal mulai hari ini
    }
    
    public Rental(int idRental, int idCustomer, int idMobil, int lamaHari, double total, 
                  Date tglMulai, Date tglSelesai, String status) {
        this.idRental = idRental;
        this.idCustomer = idCustomer;
        this.idMobil = idMobil;
        this.lamaHari = lamaHari;
        this.total = total;
        this.tglMulai = tglMulai;
        this.tglSelesai = tglSelesai;
        this.status = status;
    }
    
    // Getter dan Setter
    public int getIdRental() { return idRental;}
    public void setIdRental(int idRental) { this.idRental = idRental; }
    
    public int getIdCustomer() { return idCustomer; }
    public void setIdCustomer(int idCustomer) { this.idCustomer = idCustomer; }
    
    public int getIdMobil() { return idMobil; }
    public void setIdMobil( int idMobil) {this.idMobil = idMobil; }
    
    public int getLamaHari() { return lamaHari; }
    public void setLamaHari(int lamaHari) { this.lamaHari = lamaHari; }
    
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    
    public Date getTglMulai() { return tglMulai; }
    public void setTglMulai(Date tglMulai) { this.tglMulai = tglMulai; }
    
    public Date getTglSelesai() { return tglSelesai; }
    public void setTglSelesai(Date tglSelesai) { this.tglSelesai = tglSelesai; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public int getIdAsuransi() { return idAsuransi; }
    public void setIdAsuransi(int idAsuransi) { this.idAsuransi = idAsuransi; }
    
    public int getIdLokasiAmbil() { return idLokasiAmbil; }
    public void setIdLokasiAmbil(int idLokasiAmbil) { this.idLokasiAmbil = idLokasiAmbil; }
    
    public int getIdLokasiKembali() { return idLokasiKembali; }
    public void setIdLokasiKembali(int idLokasiKembali) { this.idLokasiKembali = idLokasiKembali; }
    
    // Method bisnis
    public double hitungTotal() {
        // Logic perhitungan total akan diimplementasikan di service
        return total;
    }
    
    public double hitungTotal(double hargaPerHari, int hari) {
        this.lamaHari = hari;
        this.total = hargaPerHari * hari;
        return this.total;
    }
    
    public void batalRental() {
        this.status = "CANCELLED";
        System.out.println("Rental ID: " + idRental + " telah dibatalkan");
    }
    
    public boolean isActive() {
        return "ACTIVE".equals(status);
    }
    
    public boolean isCompleted() {
        return "COMPLETED".equals(status);
    }
    
    public boolean isCancelled() {
        return "CANCELLED".equals(status);
    }
    
    @Override
    public String toString() {
        return "Rental [ID: " + idRental + "] Customer: " + idCustomer + " | Mobil: " + idMobil + 
               " | Lama: " + lamaHari + " hari | Total: Rp " + total + " | Status: " + status;
    }
}
