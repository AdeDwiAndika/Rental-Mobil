/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class KategoriMobil {
    private int idKategori;
    private String namaKategori;
    private String deskripsi;
    
    public KategoriMobil(int idKategori, String namaKategori, String deskripsi){
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.deskripsi = deskripsi;
    }
    
    public int getIdKategori() { 
        return idKategori; 
    }
    
    public void setIdKategori(int idKategori) { 
        this.idKategori = idKategori; 
    }
    
    public String getNamaKategori() { 
        return namaKategori; 
    }
    
    public void setNamaKategori(String namaKategori) { 
        this.namaKategori = namaKategori; 
    }
    
    public String getDeskripsi() { 
        return deskripsi; 
    }
    
    public void setDeskripsi(String deskripsi) { 
        this.deskripsi = deskripsi; 
    }
    
    // Method bisnis
    public String getDetailKategori() {
        return "Kategori: " + namaKategori + " | Deskripsi: " + deskripsi;
    }
    
    @Override
    public String toString() {
        return "KategoriMobil [ID: " + idKategori + "] " + namaKategori + " - " + deskripsi;
    }
}
