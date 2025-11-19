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
public class Maintenance {
    private int idMaint;
    private int idMobil;
    private int idStaff;
    private Date tanggal;
    private String deskripsi;
    private double biaya;
    private String jenis;
    private String status;
    
    // Constructor
    public Maintenance() {
        this.tanggal = new Date();
        this.status = "SCHEDULED";
    }
    
    public Maintenance(int idMaint, int idMobil, int idStaff, Date tanggal, String deskripsi, double biaya, String jenis, String status) {
        this.idMaint = idMaint;
        this.idMobil = idMobil;
        this.idStaff = idStaff;
        this.tanggal = tanggal;
        this.deskripsi = deskripsi;
        this.biaya = biaya;
        this.jenis = jenis;
        this.status = status;
    }
    
    // Getter dan Setter
    public int getIdMaint() { 
        return idMaint; 
    }
    
    public void setIdMaint(int idMaint) { 
        this.idMaint = idMaint; 
    }
    
    public int getIdMobil() { 
        return idMobil; 
    }
    
    public void setIdMobil(int idMobil) { 
        this.idMobil = idMobil; 
    }
    
    public int getIdStaff() { 
        return idStaff; 
    }
    
    public void setIdStaff(int idStaff) { 
        this.idStaff = idStaff; 
    }
    
    public Date getTanggal() { 
        return tanggal; 
    }
    
    public void setTanggal(Date tanggal) { 
        this.tanggal = tanggal; 
    }
    
    public String getDeskripsi() { 
        return deskripsi; 
    }
    
    public void setDeskripsi(String deskripsi) { 
        this.deskripsi = deskripsi; 
    }
    
    public double getBiaya() { 
        return biaya; 
    }
    
    public void setBiaya(double biaya) { 
        this.biaya = biaya; 
    }
    
    public String getJenis() { 
        return jenis; 
    }
    
    public void setJenis(String jenis) { 
        this.jenis = jenis; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    // Method bisnis
    public void catatMaintenance() {
        System.out.println("Mencatat maintenance untuk mobil ID: " + idMobil);
    }
    
    public double hitungBiaya() {
        // Logic perhitungan biaya bisa ditambahkan di sini
        return biaya;
    }
    
    public void jadwalMaintenance(Date tgl) {
        this.tanggal = tgl;
        this.status = "SCHEDULED";
        System.out.println("Maintenance dijadwalkan pada: " + tgl);
    }
    
    public void laporanKerusakan(String desc) {
        this.deskripsi = desc;
        this.jenis = "REPAIR";
        this.status = "REPORTED";
        System.out.println("Kerusakan dilaporkan: " + desc);
    }
    
    public void selesaikanMaintenance() {
        this.status = "COMPLETED";
        System.out.println("Maintenance untuk mobil ID: " + idMobil + " telah selesai");
    }
    
    public boolean isCompleted() {
        return "COMPLETED".equals(status);
    }
    
    public boolean isScheduled() {
        return "SCHEDULED".equals(status);
    }
    
    @Override
    public String toString() {
        return "Maintenance [ID: " + idMaint + "] Mobil: " + idMobil + " | Jenis: " + jenis + 
               " | Deskripsi: " + deskripsi + " | Biaya: Rp " + biaya + " | Status: " + status;
    }
}
