/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Montir extends Karyawan{
    private int idStaff;
    private String keahlian;
    
    public Montir(int idKaryawan, String nama, String alamat, String noTelp, String posisi, int idStaff, String keahlian) {
        super(idKaryawan, nama, alamat, noTelp, posisi);
        this.idStaff = idStaff;
        this.keahlian = keahlian;
    }
    
    // Getter dan Setter
    public int getIdStaff() { 
        return idStaff; 
    }
    
    public void setIdStaff(int idStaff) { 
        this.idStaff = idStaff; 
    }
    
    public String getKeahlian() { 
        return keahlian; 
    }
    
    public void setKeahlian(String keahlian) { 
        this.keahlian = keahlian; 
    }
    
    // Method khusus maintenance staff
    public void tugasHarusDijalankan() {
        System.out.println("Staff maintenance " + getNama() + " menjalankan tugas");
    }
    
    public void laporKerusakan(String desc) {
        System.out.println("Staff " + getNama() + " melaporkan kerusakan: " + desc);
    }
    
    @Override
    public String getInfo() {
        return "Maintenance Staff [ID: " + idStaff + "] " + getNama() + " | Keahlian: " + keahlian;
    }
}
