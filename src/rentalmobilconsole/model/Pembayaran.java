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
public class Pembayaran {
    private int idBayar;
    private int idRental;
    private double jumlah;
    private Date tanggal;
    private String metode;
    private String status;
    private String referensi;
    
    // Constructor
    public Pembayaran() {
        this.tanggal = new Date();
        this.status = "PENDING";
    }
    
    public Pembayaran(int idBayar, int idRental, double jumlah, Date tanggal, String metode, String status) {
        this.idBayar = idBayar;
        this.idRental = idRental;
        this.jumlah = jumlah;
        this.tanggal = tanggal;
        this.metode = metode;
        this.status = status;
    }
    
    // Getter dan Setter
    public int getIdBayar() { 
        return idBayar; 
    }
    
    public void setIdBayar(int idBayar) { 
        this.idBayar = idBayar; 
    }
    
    public int getIdRental() { 
        return idRental; 
    }
    
    public void setIdRental(int idRental) { 
        this.idRental = idRental; 
    }
    
    public double getJumlah() { 
        return jumlah; 
    }
    
    public void setJumlah(double jumlah) { 
        this.jumlah = jumlah; 
    }
    
    public Date getTanggal() { 
        return tanggal; 
    }
    
    public void setTanggal(Date tanggal) { 
        this.tanggal = tanggal; 
    }
    
    public String getMetode() { 
        return metode; 
    }
    
    public void setMetode(String metode) { 
        this.metode = metode; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public String getReferensi() { 
        return referensi; 
    }
    
    public void setReferensi(String referensi) { 
        this.referensi = referensi; 
    }
    
    // Method bisnis
    public void prosesPembayaran() {
        this.status = "PROCESSING";
        System.out.println("Memproses pembayaran untuk rental ID: " + idRental);
    }
    
    public void konfirmasiPembayaran() {
        this.status = "SUCCESS";
        System.out.println("Pembayaran untuk rental ID: " + idRental + " berhasil dikonfirmasi");
    }
    
    public void batalkanPembayaran() {
        this.status = "CANCELLED";
        System.out.println("Pembayaran untuk rental ID: " + idRental + " dibatalkan");
    }
    
    public boolean isSuccess() {
        return "SUCCESS".equals(status);
    }
    
    public boolean isPending() {
        return "PENDING".equals(status);
    }
    
    @Override
    public String toString() {
        return "Pembayaran [ID: " + idBayar + "] Rental: " + idRental + " | Jumlah: Rp " + jumlah + 
               " | Metode: " + metode + " | Status: " + status + " | Tanggal: " + tanggal;
    }
}
