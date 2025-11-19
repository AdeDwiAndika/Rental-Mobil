/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import rentalmobilconsole.dao.MobilDAO;
import rentalmobilconsole.model.Mobil;
import java.util.List;
import java.util.Date;
import java.util.Map;

/**
 *
 * @author Adedwi
 */
public class MobilController {
    private MobilDAO mobilDAO;
    
    public MobilController() {
        this.mobilDAO = new MobilDAO();
    }
    
    // ==================== MOBILE METHODS ====================
    
    /**
     * Menampilkan semua mobil yang tersedia
     */
    public List<Mobil> tampilkanMobilTersedia() {
        return mobilDAO.getMobilTersedia();
    }
    
    /**
     * Menampilkan semua mobil (termasuk yang tidak tersedia)
     */
    public List<Mobil> tampilkanSemuaMobil() {
        return mobilDAO.getAll();
    }
    
    /**
     * Mencari mobil berdasarkan ID
     */
    public Mobil cariMobilById(int idMobil) {
        return mobilDAO.findById(idMobil);
    }
    
    /**
     * Menambah mobil baru
     */
    public boolean tambahMobil(String platNomor, String merk, String tipe, 
                              double hargaSewa, int idKategori) {
        try {
            Mobil mobil = new Mobil();
            mobil.setPlatNomor(platNomor);
            mobil.setMerk(merk);
            mobil.setTipe(tipe);
            mobil.setHargaSewa(hargaSewa);
            mobil.setTersedia(true);
            mobil.setIdKategori(idKategori);
            
            mobilDAO.insert(mobil);
            return true;
        } catch (Exception e) {
            System.err.println("Error tambah mobil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Update data mobil
     */
    public boolean updateMobil(Mobil mobil) {
        try {
            mobilDAO.update(mobil);
            return true;
        } catch (Exception e) {
            System.err.println("Error update mobil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Hapus mobil
     */
    public boolean hapusMobil(int idMobil) {
        try {
            // Cek apakah mobil sedang disewa
            Mobil mobil = mobilDAO.findById(idMobil);
            if (mobil != null && !mobil.isTersedia()) {
                return false; // Mobil sedang disewa, tidak bisa dihapus
            }
            
            mobilDAO.delete(idMobil);
            return true;
        } catch (Exception e) {
            System.err.println("Error hapus mobil: " + e.getMessage());
            return false;
        }
    }
}
