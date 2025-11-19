/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import rentalmobilconsole.dao.*;
import rentalmobilconsole.model.*;
import java.util.List;
import java.util.Date;
import java.util.Map;

/**
 *
 * @author Adedwi
 */
public class RentalController {
    private RentalDAO rentalDAO;
    private CustomerDAO customerDAO;
    private MobilDAO mobilDAO;
    
    public RentalController() {
        this.rentalDAO = new RentalDAO();
        this.customerDAO = new CustomerDAO();
        this.mobilDAO = new MobilDAO();
    }
    
    // ==================== RENTAL METHODS ====================
    
    /**
     * Proses rental mobil
     */
    public boolean prosesRental(int idCustomer, int idMobil, int lamaHari, 
                               Date tglMulai, Date tglSelesai, int idLokasi) {
        try {
            // Validasi ketersediaan customer
            Customer customer = customerDAO.findById(idCustomer);
            if (customer == null) {
                System.err.println("Customer tidak ditemukan");
                return false;
            }
            
            // Validasi ketersediaan mobil
            Mobil mobil = mobilDAO.findById(idMobil);
            if (mobil == null) {
                System.err.println("Mobil tidak ditemukan");
                return false;
            }
            
            if (!mobil.cekKetersediaan()) {
                System.err.println("Mobil tidak tersedia");
                return false;
            }
            
            // Hitung total biaya
            double totalBiaya = mobil.getHargaSewa() * lamaHari;
            
            // Buat objek rental
            Rental rental = new Rental();
            rental.setIdCustomer(idCustomer);
            rental.setIdMobil(idMobil);
            rental.setLamaHari(lamaHari);
            rental.setTotal(totalBiaya);
            rental.setTglMulai(tglMulai);
            rental.setTglSelesai(tglSelesai);
            rental.setStatus("ACTIVE");
            rental.setIdLokasiAmbil(idLokasi);
            rental.setIdLokasiKembali(idLokasi); // Default lokasi kembali sama
            
            // Simpan ke database
            rentalDAO.insert(rental);
            
            // Update status mobil menjadi tidak tersedia
            mobil.setTersedia(false);
            mobilDAO.update(mobil);
            
            System.out.println("Rental berhasil diproses. Total: Rp " + totalBiaya);
            return true;
            
        } catch (Exception e) {
            System.err.println("Error proses rental: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Proses pengembalian mobil
     */
    public boolean prosesPengembalian(int idRental) {
        try {
            Rental rental = rentalDAO.findById(idRental);
            if (rental == null) {
                System.err.println("Rental tidak ditemukan");
                return false;
            }
            
            if (!rental.isActive()) {
                System.err.println("Rental sudah tidak aktif");
                return false;
            }
            
            // Update status rental
            rental.setStatus("COMPLETED");
            rentalDAO.update(rental);
            
            // Update status mobil menjadi tersedia
            Mobil mobil = mobilDAO.findById(rental.getIdMobil());
            if (mobil != null) {
                mobil.setTersedia(true);
                mobilDAO.update(mobil);
            }
            
            System.out.println("Pengembalian berhasil diproses");
            return true;
            
        } catch (Exception e) {
            System.err.println("Error proses pengembalian: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Batalkan rental
     */
    public boolean batalkanRental(int idRental) {
        try {
            Rental rental = rentalDAO.findById(idRental);
            if (rental == null) {
                return false;
            }
            
            // Hanya bisa membatalkan rental yang masih aktif
            if (rental.isActive()) {
                rental.setStatus("CANCELLED");
                rentalDAO.update(rental);
                
                // Kembalikan status mobil
                Mobil mobil = mobilDAO.findById(rental.getIdMobil());
                if (mobil != null) {
                    mobil.setTersedia(true);
                    mobilDAO.update(mobil);
                }
                return true;
            }
            return false;
            
        } catch (Exception e) {
            System.err.println("Error batalkan rental: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tampilkan semua rental
     */
    public List<Rental> tampilkanSemuaRental() {
        return rentalDAO.getAll();
    }
    
    /**
     * Tampilkan rental aktif
     */
    public List<Rental> tampilkanRentalAktif() {
        return rentalDAO.getRentalAktif();
    }
    
    /**
     * Tampilkan riwayat rental customer
     */
    public List<Rental> tampilkanRiwayatCustomer(int idCustomer) {
        return rentalDAO.getRentalByCustomer(idCustomer);
    }
    
    public Rental cariRentalById(int id){
        return rentalDAO.findById(id);
    }
    
    public List<Map<String, Object>> getTop5MobilPalingPopuler() {
        return rentalDAO.getTop5MobilPalingPopuler();
    }
}
