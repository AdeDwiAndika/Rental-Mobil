/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Asuransi {
    private int idAsuransi;
    private String namaAsuransi;
    private String deskripsi;
    private double biaya;
    private double coverage;
    private boolean isActive;
    
    // Constructor
    public Asuransi() {
        this.isActive = true;
    }
    
    public Asuransi(int idAsuransi, String namaAsuransi, String deskripsi, double biaya, double coverage, boolean isActive) {
        this.idAsuransi = idAsuransi;
        this.namaAsuransi = namaAsuransi;
        this.deskripsi = deskripsi;
        this.biaya = biaya;
        this.coverage = coverage;
        this.isActive = isActive;
    }
    
    // Getter dan Setter
    public int getIdAsuransi() { 
        return idAsuransi; 
    }
    
    public void setIdAsuransi(int idAsuransi) { 
        this.idAsuransi = idAsuransi; 
    }
    
    public String getNamaAsuransi() { 
        return namaAsuransi; 
    }
    
    public void setNamaAsuransi(String namaAsuransi) { 
        this.namaAsuransi = namaAsuransi; 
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
    
    public double getCoverage() { 
        return coverage; 
    }
    
    public void setCoverage(double coverage) { 
        this.coverage = coverage; 
    }
    
    public boolean isActive() { 
        return isActive; 
    }
    
    public void setActive(boolean isActive) { 
        this.isActive = isActive; 
    }
    
    // Method bisnis
    public void aktifkanAsuransi() {
        this.isActive = true;
        System.out.println("Asuransi " + namaAsuransi + " diaktifkan");
    }
    
    public void nonaktifkanAsuransi() {
        this.isActive = false;
        System.out.println("Asuransi " + namaAsuransi + " dinonaktifkan");
    }
    
    public double hitungPremi(int hari) {
        return biaya * hari;
    }
    
    public double hitungKlaim(double kerugian) {
        if (kerugian <= coverage) {
            return kerugian;
        }
        return coverage;
    }
    
    @Override
    public String toString() {
        String status = isActive ? "Aktif" : "Tidak Aktif";
        return "Asuransi [ID: " + idAsuransi + "] " + namaAsuransi + 
               " | Biaya: Rp " + biaya + "/hari | Coverage: Rp " + coverage + " | Status: " + status;
    }
}
