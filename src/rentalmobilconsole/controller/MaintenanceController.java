/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import rentalmobilconsole.dao.MaintenanceDAO;
import rentalmobilconsole.model.Maintenance;
import java.util.List;
import java.util.Map;
import java.util.Date;
import rentalmobilconsole.model.Mobil;
import rentalmobilconsole.dao.MobilDAO;

/**
 *
 * @author Adedwi
 */
public class MaintenanceController {
    private MaintenanceDAO maintenanceDAO;
    private MobilDAO mobilDAO;
    
    public MaintenanceController(){
        this.maintenanceDAO = new MaintenanceDAO();
        this.mobilDAO = new MobilDAO();
    }
    
    // ==================== MAINTENANCE METHODS ====================
    
    /**
     * Jadwalkan maintenance mobil
     */
    public boolean jadwalMaintenance(int idMobil, Date tanggal, String deskripsi) {
        try {
            Mobil mobil = mobilDAO.findById(idMobil);
            if (mobil == null) {
                System.err.println("Mobil tidak ditemukan");
                return false;
            }
            
            // Jika mobil sedang disewa, tidak bisa dijadwalkan maintenance
            if (!mobil.isTersedia()) {
                System.err.println("Mobil sedang disewa, tidak bisa dijadwalkan maintenance");
                return false;
            }
            
            Maintenance maintenance = new Maintenance();
            maintenance.setIdMobil(idMobil);
            maintenance.setTanggal(tanggal);
            maintenance.setDeskripsi(deskripsi);
            maintenance.setJenis("SCHEDULED");
            maintenance.setStatus("SCHEDULED");
            maintenance.setBiaya(0); // Biaya akan diisi saat maintenance selesai
            
            maintenanceDAO.insert(maintenance);
            
            // Update status mobil menjadi maintenance
            mobil.setTersedia(false);
            mobilDAO.update(mobil);
            
            System.out.println("Maintenance berhasil dijadwalkan");
            return true;
            
        } catch (Exception e) {
            System.err.println("Error jadwal maintenance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Laporan kerusakan mobil
     */
    public boolean laporanKerusakan(int idMobil, String deskripsi) {
        try {
            Maintenance maintenance = new Maintenance();
            maintenance.setIdMobil(idMobil);
            maintenance.setTanggal(new Date());
            maintenance.setDeskripsi(deskripsi);
            maintenance.setJenis("REPAIR");
            maintenance.setStatus("REPORTED");
            maintenance.setBiaya(0);
            
            maintenanceDAO.insert(maintenance);
            
            System.out.println("Laporan kerusakan berhasil disimpan");
            return true;
            
        } catch (Exception e) {
            System.err.println("Error laporan kerusakan: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Selesaikan maintenance
     */
    public boolean selesaikanMaintenance(int idMaintenance, double biaya, String catatan) {
        try {
            Maintenance maintenance = maintenanceDAO.findById(idMaintenance);
            if (maintenance == null) {
                return false;
            }
            
            maintenance.setBiaya(biaya);
            maintenance.setStatus("COMPLETED");
            if (catatan != null && !catatan.isEmpty()) {
                maintenance.setDeskripsi(maintenance.getDeskripsi() + " - " + catatan);
            }
            
            maintenanceDAO.update(maintenance);
            
            // Kembalikan status mobil menjadi tersedia
            Mobil mobil = mobilDAO.findById(maintenance.getIdMobil());
            if (mobil != null) {
                mobil.setTersedia(true);
                mobilDAO.update(mobil);
            }
            
            System.out.println("Maintenance selesai. Biaya: Rp " + biaya);
            return true;
            
        } catch (Exception e) {
            System.err.println("Error selesaikan maintenance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tampilkan semua maintenance
     */
    public List<Maintenance> tampilkanSemuaMaintenace() {
        return maintenanceDAO.getAll();
    }
    
    /**
     * Tampilkan maintenance scheduled
     */
    public List<Maintenance> tampilkanMaintenanceScheduled() {
        return maintenanceDAO.getMaintenanceScheduled();
    }
    
    public Maintenance cariMaintenanceById(int id) {
        return maintenanceDAO.findById(id);
    }
    
    public double hitungBiayaMaintenanceBulanan(int bulan, int tahun) {
        // Implementasi sederhana - hitung total biaya maintenance bulan tertentu
        List<Maintenance> maintenanceList = maintenanceDAO.getAll();
        double total = 0;

        for (Maintenance m : maintenanceList) {
            if (m.getTanggal().getMonth() + 1 == bulan && 
                m.getTanggal().getYear() + 1900 == tahun) {
                total += m.getBiaya();
            }
        }

        return total;
    }

    public boolean tambahMaintenance(int idMobil, String deskripsi, double biaya, Date tglMaintenace) {
        try {
            Maintenance maintenance = new Maintenance();
            maintenance.setIdMobil(idMobil);
            maintenance.setDeskripsi(deskripsi);
            maintenance.setBiaya(biaya);
            maintenance.setTanggal(tglMaintenace);
            
            maintenanceDAO.insert(maintenance);
            return true;
            
        } catch (Exception e) {
            System.err.println("Error tambah maintenance: " + e.getMessage());
            return false;
        }
    }
    
}
