/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class MetodePembayaran {
    private int idMetode;
    private String namaMetode;
    private String deskripsi;
    private boolean isActive;
    private double biayaAdmin;
    
    // Constructor
    public MetodePembayaran() {
        this.isActive = true;
    }
    
    public MetodePembayaran(int idMetode, String namaMetode, String deskripsi, boolean isActive, double biayaAdmin) {
        this.idMetode = idMetode;
        this.namaMetode = namaMetode;
        this.deskripsi = deskripsi;
        this.isActive = isActive;
        this.biayaAdmin = biayaAdmin;
    }
    
    // Getter dan Setter
    public int getIdMetode() { 
        return idMetode; 
    }
    
    public void setIdMetode(int idMetode) { 
        this.idMetode = idMetode; 
    }
    
    public String getNamaMetode() { 
        return namaMetode; 
    }
    
    public void setNamaMetode(String namaMetode) { 
        this.namaMetode = namaMetode; 
    }
    
    public String getDeskripsi() { 
        return deskripsi; 
    }
    
    public void setDeskripsi(String deskripsi) { 
        this.deskripsi = deskripsi; 
    }
    
    public boolean isActive() { 
        return isActive; 
    }
    
    public void setActive(boolean isActive) { 
        this.isActive = isActive; 
    }
    
    public double getBiayaAdmin() { 
        return biayaAdmin; 
    }
    
    public void setBiayaAdmin(double biayaAdmin) { 
        this.biayaAdmin = biayaAdmin; 
    }
    
    // Method bisnis
    public void prosesMetode() {
        System.out.println("Memproses pembayaran dengan metode: " + namaMetode);
    }
    
    public double hitungTotalDenganBiaya(double amount) {
        return amount + biayaAdmin;
    }
    
    @Override
    public String toString() {
        String status = isActive ? "Aktif" : "Tidak Aktif";
        return "MetodePembayaran [ID: " + idMetode + "] " + namaMetode + 
               " | Biaya Admin: Rp " + biayaAdmin + " | Status: " + status;
    }
}
