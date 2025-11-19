/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;
import rentalmobilconsole.dao.*;
import rentalmobilconsole.model.*;
/**
 *
 * @author Adedwi
 */
public class LaporanController {

    private RentalDAO rentalDAO;
    private PembayaranDAO pembayaranDAO;
    private MaintenanceDAO maintenanceDAO;
    private CustomerDAO customerDAO;

    public LaporanController() {
        this.rentalDAO = new RentalDAO();
        this.pembayaranDAO = new PembayaranDAO();
        this.maintenanceDAO = new MaintenanceDAO();
        this.customerDAO = new CustomerDAO();
    }    
    // ==================== REPORT METHODS ====================
    
    /**
     * Generate laporan pendapatan
     */
    public double hitungPendapatanBulanan(int bulan, int tahun) {
        List<Pembayaran> pembayaranList = pembayaranDAO.getPembayaranByBulan(bulan, tahun);
        double total = 0;
        
        for (Pembayaran p : pembayaranList) {
            if (p.isSuccess()) {
                total += p.getJumlah();
            }
        }
        
        return total;
    }
    
    /**
     * Generate laporan mobil paling populer
     */
    public String mobilPalingPopuler() {
        return rentalDAO.getMobilPalingPopuler();
    }

    // Method tambahan untuk view
    public boolean hapusCustomer(int idCustomer) {
        try {
            customerDAO.delete(idCustomer);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Rental cariRentalById(int id) {
        return rentalDAO.findById(id);
    }

    public Maintenance cariMaintenanceById(int id) {
        return maintenanceDAO.findById(id);
    }

    public List<Map<String, Object>> getTop5MobilPalingPopuler() {
        return rentalDAO.getTop5MobilPalingPopuler();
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
}
