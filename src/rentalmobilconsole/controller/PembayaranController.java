/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import rentalmobilconsole.dao.PembayaranDAO;
import rentalmobilconsole.model.Pembayaran;
import java.util.List;
import java.util.Date;
import java.util.Map;
import rentalmobilconsole.model.Rental;
import rentalmobilconsole.dao.RentalDAO;

/**
 *
 * @author Adedwi
 */
public class PembayaranController {
    
    private PembayaranDAO pembayaranDAO;
    private RentalDAO rentalDAO;
    
    public PembayaranController(){
        this.rentalDAO = new RentalDAO();
        this.pembayaranDAO = new PembayaranDAO();
    }
        // ==================== PAYMENT METHODS ====================
    
    public boolean prosesPembayaran(int idRental, String metodePembayaran) {
        try {
            Rental rental = rentalDAO.findById(idRental);
            if (rental == null) {
                System.err.println("Rental tidak ditemukan");
                return false;
            }
            
            // Buat objek pembayaran
            Pembayaran pembayaran = new Pembayaran();
            pembayaran.setIdRental(idRental);
            pembayaran.setJumlah(rental.getTotal());
            pembayaran.setMetode(metodePembayaran);
            pembayaran.setTanggal(new Date());
            pembayaran.setStatus("SUCCESS");
            
            // Simpan pembayaran
            pembayaranDAO.insert(pembayaran);
            
            System.out.println("Pembayaran berhasil diproses: Rp " + rental.getTotal());
            return true;
            
        } catch (Exception e) {
            System.err.println("Error proses pembayaran: " + e.getMessage());
            return false;
        }
    }

    public boolean prosesPembayaran(int idRental, double jumlah, String metodePembayaran) {
        try {
            Pembayaran pembayaran = new Pembayaran();
            pembayaran.setIdRental(idRental);
            pembayaran.setJumlah(jumlah);
            pembayaran.setMetode(metodePembayaran);
            pembayaran.setTanggal(new Date());
            
            pembayaranDAO.insert(pembayaran);
            
            System.out.println("Pembayaran berhasil diproses: Rp " + String.format("%,.2f", jumlah));
            return true;
            
        } catch (Exception e) {
            System.err.println("Error proses pembayaran: " + e.getMessage());
            return false;
        }
    }
    
    public List<Pembayaran> tampilkanRiwayatPembayaran() {
        return pembayaranDAO.getAll();
    }

    public Pembayaran cariPembayaranByRental(int idRental) {
        return pembayaranDAO.findByRentalId(idRental);
    }
    
    public Pembayaran cariPembayaranById(int id) {
        return pembayaranDAO.findById(id);
    }
    
    public List<Pembayaran> tampilkanSemuaPembayaran() {
        return pembayaranDAO.getAll();
    }
}
