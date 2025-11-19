/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.console;

import rentalmobilconsole.controller.MaintenanceController;
import rentalmobilconsole.model.Maintenance;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Adedwi
 */

public class PerawatanConsole {
    private Scanner scanner;
    private MaintenanceController controller;
    private SimpleDateFormat dateFormat;
    
    public PerawatanConsole(Scanner scanner, MaintenanceController controller) {
        this.scanner = scanner;
        this.controller = controller;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    public void display() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n===== MENU PERAWATAN =====");
            System.out.println("1. Tampilkan Semua Perawatan");
            System.out.println("2. Cari Perawatan (by ID)");
            System.out.println("3. Tambah Perawatan Baru");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih (1-4): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    tampilkanSemuaPerawatan();
                    break;
                case "2":
                    cariPerawatan();
                    break;
                case "3":
                    tambahPerawatan();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void tampilkanSemuaPerawatan() {
        System.out.println("\n--- Daftar Semua Perawatan ---");
        try {
            List<Maintenance> maintenances = controller.tampilkanSemuaMaintenace();
            
            if (maintenances == null || maintenances.isEmpty()) {
                System.out.println("Tidak ada data perawatan.");
                return;
            }
            
            System.out.println(String.format("%-5s %-10s %-20s %-15s %-12s", 
                "ID", "Mobil", "Deskripsi", "Tanggal", "Biaya (Rp)"));
            System.out.println("===========================================================================");
            
            for (Maintenance m : maintenances) {
                System.out.println(String.format("%-5s %-10s %-20s %-15s %-12s", 
                    m.getIdMaint(), m.getIdMobil(), m.getDeskripsi(), 
                    dateFormat.format(m.getTanggal()), m.getBiaya()));
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void cariPerawatan() {
        System.out.print("\n--- Cari Perawatan ---\nMasukkan ID Perawatan: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Maintenance maintenance = controller.cariMaintenanceById(id);
            
            if (maintenance != null) {
                System.out.println("\nData Ditemukan:");
                System.out.println("ID: " + maintenance.getIdMaint());
                System.out.println("ID Mobil: " + maintenance.getIdMobil());
                System.out.println("Deskripsi: " + maintenance.getDeskripsi());
                System.out.println("Tanggal: " + dateFormat.format(maintenance.getTanggal()));
                System.out.println("Biaya: Rp " + String.format("%,.2f", maintenance.getBiaya()));
            } else {
                System.out.println("Perawatan dengan ID " + id + " tidak ditemukan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
    
    private void tambahPerawatan() {
        System.out.println("\n--- Tambah Perawatan Baru ---");
        try {
            System.out.print("ID Mobil: ");
            int idMobil = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Deskripsi Perawatan: ");
            String deskripsi = scanner.nextLine().trim();
            
            System.out.print("Biaya Perawatan: Rp ");
            double biaya = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Tanggal Perawatan (dd/MM/yyyy): ");
            Date tglPerawatan = dateFormat.parse(scanner.nextLine().trim());
            
            System.out.println("\nRingkasan:");
            System.out.println("ID Mobil: " + idMobil);
            System.out.println("Deskripsi: " + deskripsi);
            System.out.println("Biaya: Rp " + String.format("%,.2f", biaya));
            System.out.println("Tanggal: " + dateFormat.format(tglPerawatan));
            
            System.out.print("\nLanjutkan? (y/n): ");
            if (scanner.nextLine().trim().toLowerCase().equals("y")) {
                if (controller.tambahMaintenance(idMobil, deskripsi, biaya, tglPerawatan)) {
                    System.out.println("Perawatan berhasil ditambahkan!");
                } else {
                    System.out.println("Gagal menambahkan perawatan!");
                }
            } else {
                System.out.println("Operasi dibatalkan.");
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

