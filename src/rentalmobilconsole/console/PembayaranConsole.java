/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.console;

import rentalmobilconsole.controller.PembayaranController;
import rentalmobilconsole.model.Pembayaran;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Adedwi
 */

public class PembayaranConsole {
    private Scanner scanner;
    private PembayaranController controller;
    private SimpleDateFormat dateFormat;
    
    public PembayaranConsole(Scanner scanner, PembayaranController controller) {
        this.scanner = scanner;
        this.controller = controller;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    public void display() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n===== MENU PEMBAYARAN =====");
            System.out.println("1. Tampilkan Semua Pembayaran");
            System.out.println("2. Cari Pembayaran (by ID)");
            System.out.println("3. Proses Pembayaran Baru");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih (1-4): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    tampilkanSemuaPembayaran();
                    break;
                case "2":
                    cariPembayaran();
                    break;
                case "3":
                    prosesPembayaran();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void tampilkanSemuaPembayaran() {
        System.out.println("\n--- Daftar Semua Pembayaran ---");
        try {
            List<Pembayaran> pembayarans = controller.tampilkanSemuaPembayaran();
            
            if (pembayarans == null || pembayarans.isEmpty()) {
                System.out.println("Tidak ada data pembayaran.");
                return;
            }
            
            System.out.println(String.format("%-5s %-10s %-12s %-15s %-10s", 
                "ID", "Rental", "Jumlah (Rp)", "Tanggal", "Metode"));
            System.out.println("===========================================================================");
            
            for (Pembayaran p : pembayarans) {
                System.out.println(String.format("%-5s %-10s %-12s %-15s %-10s", 
                    p.getIdBayar(), p.getIdRental(), p.getJumlah(), 
                    dateFormat.format(p.getTanggal()), p.getMetode()));
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void cariPembayaran() {
        System.out.print("\n--- Cari Pembayaran ---\nMasukkan ID Pembayaran: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Pembayaran pembayaran = controller.cariPembayaranById(id);
            
            if (pembayaran != null) {
                System.out.println("\nData Ditemukan:");
                System.out.println("ID: " + pembayaran.getIdBayar());
                System.out.println("ID Rental: " + pembayaran.getIdRental());
                System.out.println("Jumlah: Rp " + String.format("%,.2f", pembayaran.getJumlah()));
                System.out.println("Tanggal: " + dateFormat.format(pembayaran.getTanggal()));
                System.out.println("Metode: " + pembayaran.getMetode());
            } else {
                System.out.println("Pembayaran dengan ID " + id + " tidak ditemukan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
    
    private void prosesPembayaran() {
        System.out.println("\n--- Proses Pembayaran Baru ---");
        try {
            System.out.print("ID Rental: ");
            int idRental = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Jumlah Pembayaran: Rp ");
            double jumlah = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.println("\nPilih Metode Pembayaran:");
            System.out.println("1. Transfer Bank");
            System.out.println("2. Kartu Kredit");
            System.out.println("3. Cash");
            System.out.print("Pilih (1-3): ");
            
            String metodeChoice = scanner.nextLine().trim();
            String metode;
            switch (metodeChoice) {
                case "1":
                    metode = "Transfer Bank";
                    break;
                case "2":
                    metode = "Kartu Kredit";
                    break;
                case "3":
                    metode = "Cash";
                    break;
                default:
                    System.out.println("Metode tidak valid!");
                    return;
            }
            
            System.out.println("\nRingkasan Pembayaran:");
            System.out.println("ID Rental: " + idRental);
            System.out.println("Jumlah: Rp " + String.format("%,.2f", jumlah));
            System.out.println("Metode: " + metode);
            
            System.out.print("\nLanjutkan? (y/n): ");
            if (scanner.nextLine().trim().toLowerCase().equals("y")) {
                if (controller.prosesPembayaran(idRental, jumlah, metode)) {
                    System.out.println("Pembayaran berhasil diproses!");
                } else {
                    System.out.println("Gagal memproses pembayaran!");
                }
            } else {
                System.out.println("Operasi dibatalkan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Masukkan angka yang valid!");
        }
    }
}

