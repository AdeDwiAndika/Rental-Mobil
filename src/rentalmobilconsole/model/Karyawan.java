/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Karyawan extends Person {
    private int idKaryawan;
    private String posisi;
    
    public Karyawan(int idKaryawan, String posisi, String nama, String alamat, String noTelp){
        super(nama, alamat, noTelp);
        this.idKaryawan = idKaryawan;
        this.posisi = posisi;
    }
    
    public int getIdKaryawan() { return idKaryawan; }
    public void setIdKaryawan(int idKaryawan) { this.idKaryawan = idKaryawan; }
    
    public String getPosisi() { return posisi; }
    public void setPosisi(String posisi) { this.posisi = posisi; }
    
    public void masukKerja() {
        System.out.println("Karyawan " + nama + " masuk kerja sebagai " + posisi);
    }
    
    @Override
    public String getInfo(){
        return "Karyawan: " + nama + " | Posisi: " + posisi + " | Telp: " + noTelp;
    }
}
