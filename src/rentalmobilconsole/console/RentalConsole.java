/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.console;

import rentalmobilconsole.controller.*;
import rentalmobilconsole.model.Rental;
import rentalmobilconsole.model.Mobil;
import rentalmobilconsole.model.Customer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Adedwi
 */

public class RentalConsole {
    private Scanner scanner;
    private RentalController rentalController;
    private MobilController mobilController;
    private CustomerController customerController;
    private SimpleDateFormat dateFormat;
    
    public RentalConsole(Scanner scanner, RentalController controller) {
        this.scanner = scanner;
        this.rentalController = controller;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    public void display() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n===== MENU RENTAL =====");
            System.out.println("1. Tampilkan Semua Rental");
            System.out.println("2. Proses Rental Baru");
            System.out.println("3. Proses Pengembalian Mobil");
            System.out.println("4. Cari Rental (by ID)");
            System.out.println("5. Kembali ke Menu Utama");
            System.out.print("Pilih (1-5): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    tampilkanSemuaRental();
                    break;
                case "2":
                    prosesRentalBaru();
                    break;
                case "3":
                    prosesPengembalian();
                    break;
                case "4":
                    cariRental();
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void tampilkanSemuaRental() {
        System.out.println("\n--- Daftar Semua Rental ---");
        try {
            List<Rental> rentals = rentalController.tampilkanSemuaRental();
            
            if (rentals == null || rentals.isEmpty()) {
                System.out.println("Tidak ada data rental.");
                return;
            }
            
            System.out.println(String.format("%-5s %-10s %-10s %-8s %-12s %-10s", 
                "ID", "Customer", "Mobil", "Hari", "Total (Rp)", "Status"));
            System.out.println("===========================================================================");
            
            for (Rental r : rentals) {
                System.out.println(String.format("%-5s %-10s %-10s %-8s %-12s %-10s", 
                    r.getIdRental(), r.getIdCustomer(), r.getIdMobil(), 
                    r.getLamaHari(), r.getTotal(), r.getStatus()));
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void prosesRentalBaru() {
        System.out.println("\n--- Proses Rental Baru ---");
        try {
            System.out.print("ID Pelanggan: ");
            int idCustomer = Integer.parseInt(scanner.nextLine().trim());
            
            Customer customer = customerController.cariCustomerById(idCustomer);
            if (customer == null) {
                System.out.println("Pelanggan tidak ditemukan!");
                return;
            }
            
            System.out.print("ID Mobil: ");
            int idMobil = Integer.parseInt(scanner.nextLine().trim());
            
            Mobil mobil = mobilController.cariMobilById(idMobil);
            if (mobil == null) {
                System.out.println("Mobil tidak ditemukan!");
                return;
            }
            
            if (!mobil.cekKetersediaan()) {
                System.out.println("Mobil tidak tersedia!");
                return;
            }
            
            System.out.print("Lama Sewa (hari): ");
            int lamaHari = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Tanggal Mulai (dd/MM/yyyy): ");
            Date tglMulai = dateFormat.parse(scanner.nextLine().trim());
            
            System.out.print("Tanggal Selesai (dd/MM/yyyy): ");
            Date tglSelesai = dateFormat.parse(scanner.nextLine().trim());
            
            System.out.print("ID Lokasi Ambil: ");
            int idLokasi = Integer.parseInt(scanner.nextLine().trim());
            
            double estimasiTotal = mobil.getHargaSewa() * lamaHari;
            System.out.println("\nRingkasan:");
            System.out.println("Pelanggan: " + customer.getNama());
            System.out.println("Mobil: " + mobil.getMerk() + " - " + mobil.getTipe());
            System.out.println("Lama Sewa: " + lamaHari + " hari");
            System.out.println("Estimasi Total: Rp " + String.format("%,.2f", estimasiTotal));
            
            System.out.print("\nLanjutkan? (y/n): ");
            if (scanner.nextLine().trim().toLowerCase().equals("y")) {
                if (rentalController.prosesRental(idCustomer, idMobil, lamaHari, tglMulai, tglSelesai, idLokasi)) {
                    System.out.println("Rental berhasil diproses!");
                } else {
                    System.out.println("Gagal memproses rental!");
                }
            } else {
                System.out.println("Operasi dibatalkan.");
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void prosesPengembalian() {
        System.out.print("\n--- Proses Pengembalian Mobil ---\nMasukkan ID Rental: ");
        try {
            int idRental = Integer.parseInt(scanner.nextLine().trim());
            
            Rental rental = rentalController.cariRentalById(idRental);
            if (rental == null) {
                System.out.println("Rental tidak ditemukan!");
                return;
            }
            
            if (!rental.isActive()) {
                System.out.println("Rental sudah tidak aktif!");
                return;
            }
            
            System.out.println("\nData Rental:");
            System.out.println("ID Rental: " + rental.getIdRental());
            System.out.println("ID Mobil: " + rental.getIdMobil());
            System.out.println("Status: " + rental.getStatus());
            
            System.out.print("\nLanjutkan pengembalian? (y/n): ");
            if (scanner.nextLine().trim().toLowerCase().equals("y")) {
                if (rentalController.prosesPengembalian(idRental)) {
                    System.out.println("Pengembalian berhasil diproses!");
                } else {
                    System.out.println("Gagal memproses pengembalian!");
                }
            } else {
                System.out.println("Operasi dibatalkan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
    
    private void cariRental() {
        System.out.print("\n--- Cari Rental ---\nMasukkan ID Rental: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Rental rental = rentalController.cariRentalById(id);
            
            if (rental != null) {
                System.out.println("\nData Ditemukan:");
                System.out.println("ID Rental: " + rental.getIdRental());
                System.out.println("ID Customer: " + rental.getIdCustomer());
                System.out.println("ID Mobil: " + rental.getIdMobil());
                System.out.println("Lama Hari: " + rental.getLamaHari());
                System.out.println("Total: Rp " + String.format("%,.2f", rental.getTotal()));
                System.out.println("Status: " + rental.getStatus());
                System.out.println("Tgl Mulai: " + dateFormat.format(rental.getTglMulai()));
                System.out.println("Tgl Selesai: " + dateFormat.format(rental.getTglSelesai()));
            } else {
                System.out.println("Rental dengan ID " + id + " tidak ditemukan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
}

