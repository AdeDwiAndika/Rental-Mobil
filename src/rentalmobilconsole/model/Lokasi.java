/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Lokasi {
    private int idLokasi;
    private String alamatAmbil;
    private String alamatKembali;
    private String kota;
    private String kodePos;
    private boolean isActive;
    
    // Constructor
    public Lokasi() {
        this.isActive = true;
    }
    
    public Lokasi(int idLokasi, String alamatAmbil, String alamatKembali, String kota, String kodePos, boolean isActive) {
        this.idLokasi = idLokasi;
        this.alamatAmbil = alamatAmbil;
        this.alamatKembali = alamatKembali;
        this.kota = kota;
        this.kodePos = kodePos;
        this.isActive = isActive;
    }
    
    // Getter dan Setter
    public int getIdLokasi() { 
        return idLokasi; 
    }
    
    public void setIdLokasi(int idLokasi) { 
        this.idLokasi = idLokasi; 
    }
    
    public String getAlamatAmbil() { 
        return alamatAmbil; 
    }
    
    public void setAlamatAmbil(String alamatAmbil) { 
        this.alamatAmbil = alamatAmbil; 
    }
    
    public String getAlamatKembali() { 
        return alamatKembali; 
    }
    
    public void setAlamatKembali(String alamatKembali) { 
        this.alamatKembali = alamatKembali; 
    }
    
    public String getKota() { 
        return kota; 
    }
    
    public void setKota(String kota) { 
        this.kota = kota; 
    }
    
    public String getKodePos() { 
        return kodePos; 
    }
    
    public void setKodePos(String kodePos) { 
        this.kodePos = kodePos; 
    }
    
    public boolean isActive() { 
        return isActive; 
    }
    
    public void setActive(boolean isActive) { 
        this.isActive = isActive; 
    }
    
    // Method bisnis
    public String getAlamatLengkap() {
        return alamatAmbil + ", " + kota + " " + kodePos;
    }
    
    public String getAlamatKembaliLengkap() {
        if (alamatKembali != null && !alamatKembali.isEmpty()) {
            return alamatKembali + ", " + kota + " " + kodePos;
        }
        return getAlamatLengkap(); // Default ke alamat ambil jika tidak ada alamat kembali spesifik
    }
    
    public void setAlamatSama() {
        this.alamatKembali = this.alamatAmbil;
    }
    
    @Override
    public String toString() {
        String status = isActive ? "Aktif" : "Tidak Aktif";
        return "Lokasi [ID: " + idLokasi + "] " + getAlamatLengkap() + " | Status: " + status;
    }
}
