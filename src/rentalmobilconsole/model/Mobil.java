/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Mobil {
    private int idMobil;
    private String platNomor;
    private String merk;
    private String tipe;
    private double hargaSewa;
    private boolean tersedia;
    private int idKategori;
    private String namaKategori;
    
    public Mobil(){}
    
    public Mobil(int idMobil, String platNomor, String merk, String tipe, double hargaSewa, boolean tersedia, int idKategori){
        this.idMobil = idMobil;
        this.platNomor = platNomor;
        this.merk = merk;
        this.tipe = tipe;
        this.hargaSewa = hargaSewa;
        this.tersedia = tersedia;
        this.idKategori = idKategori;
    }
    
    public int getIdMobil() { return idMobil; }
    public void setIdMobil(int idMobil) { this.idMobil = idMobil; }
    
    public String getPlatNomor() { return platNomor; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }
    
    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }
    
    public String getTipe() { return tipe; }
    public void setTipe(String tipe) { this.tipe = tipe; }
    
    public double getHargaSewa() { return hargaSewa; }
    public void setHargaSewa(double hargaSewa) { this.hargaSewa = hargaSewa; }
    
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }
    
    public int getIdKategori() { return idKategori; }
    public void setIdKategori(int idKategori) { this.idKategori = idKategori; }
    
    public String getNamaKategori() { return namaKategori; }
    public void setNamaKategori(String namaKategori) { this.namaKategori = namaKategori; }
    
    // Method bisnis
    public void sewa() {
        if (tersedia) {
            tersedia = false;
            System.out.println("Mobil " + merk + " " + tipe + " berhasil disewa");
        } else {
            System.out.println("Mobil " + merk + " " + tipe + " tidak tersedia");
        }
    }
    
    public void kembalikan() {
        tersedia = true;
        System.out.println("Mobil " + merk + " " + tipe + " berhasil dikembalikan");
    }
    
    public boolean cekKetersediaan() {
        return tersedia;
    }
    
    public double hitungBiayaSewa(int hari) {
        return hargaSewa * hari;
    }
    
    @Override
    public String toString() {
        String status = tersedia ? "Tersedia" : "Tidak Tersedia";
        return "Mobil [ID: " + idMobil + "] " + merk + " " + tipe + " | Plat: " + platNomor + 
               " | Harga: Rp " + hargaSewa + "/hari | Status: " + status;
    }
}
