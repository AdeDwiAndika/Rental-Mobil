/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.console;

import rentalmobilconsole.controller.MobilController;
import rentalmobilconsole.model.Mobil;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Adedwi
 */

public class MobilConsole {
    private Scanner scanner;
    private MobilController controller;
    
    public MobilConsole(Scanner scanner, MobilController controller) {
        this.scanner = scanner;
        this.controller = controller;
    }
    
    public void display() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n===== MENU MOBIL =====");
            System.out.println("1. Tampilkan Mobil Tersedia");
            System.out.println("2. Tampilkan Semua Mobil");
            System.out.println("3. Cari Mobil (by ID)");
            System.out.println("4. Tambah Mobil Baru");
            System.out.println("5. Update Data Mobil");
            System.out.println("6. Hapus Mobil");
            System.out.println("7. Kembali ke Menu Utama");
            System.out.print("Pilih (1-7): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    tampilkanMobilTersedia();
                    break;
                case "2":
                    tampilkanSemuaMobil();
                    break;
                case "3":
                    cariMobil();
                    break;
                case "4":
                    tambahMobil();
                    break;
                case "5":
                    updateMobil();
                    break;
                case "6":
                    hapusMobil();
                    break;
                case "7":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void tampilkanMobilTersedia() {
        System.out.println("\n--- Daftar Mobil Tersedia ---");
        try {
            List<Mobil> mobils = controller.tampilkanMobilTersedia();
            
            if (mobils == null || mobils.isEmpty()) {
                System.out.println("Tidak ada mobil yang tersedia.");
                return;
            }
            
            cetakTabelMobil(mobils);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void tampilkanSemuaMobil() {
        System.out.println("\n--- Daftar Semua Mobil ---");
        try {
            
            List<Mobil> mobils = controller.tampilkanSemuaMobil();
            
            if (mobils == null || mobils.isEmpty()) {
                System.out.println("Tidak ada data mobil.");
                return;
            }
            
            cetakTabelMobil(mobils);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void cetakTabelMobil(List<Mobil> mobils) {
        System.out.println(String.format("%-5s %-12s %-15s %-15s %-12s %-10s", 
            "ID", "Plat Nomor", "Merk", "Tipe", "Harga/Hari", "Status"));
        System.out.println("================================================================================");
        
        for (Mobil m : mobils) {
            String status = m.isTersedia() ? "Tersedia" : "Disewa";
            System.out.println(String.format("%-5s %-12s %-15s %-15s %-12s %-10s", 
                m.getIdMobil(), m.getPlatNomor(), m.getMerk(), m.getTipe(), 
                m.getHargaSewa(), status));
        }
    }
    
    private void cariMobil() {
        System.out.print("\n--- Cari Mobil ---\nMasukkan ID Mobil: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Mobil mobil = controller.cariMobilById(id);
            
            if (mobil != null) {
                System.out.println("\nData Ditemukan:");
                System.out.println("ID: " + mobil.getIdMobil());
                System.out.println("Plat Nomor: " + mobil.getPlatNomor());
                System.out.println("Merk: " + mobil.getMerk());
                System.out.println("Tipe: " + mobil.getTipe());
                System.out.println("Harga/Hari: Rp " + String.format("%,.2f", mobil.getHargaSewa()));
                System.out.println("Status: " + (mobil.isTersedia() ? "Tersedia" : "Disewa"));
            } else {
                System.out.println("Mobil dengan ID " + id + " tidak ditemukan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
    
    private void tambahMobil() {
        System.out.println("\n--- Tambah Mobil Baru ---");
        try {
            
             List<Mobil> mobils = controller.tampilkanSemuaMobil();
            
            if (mobils == null || mobils.isEmpty()) {
                System.out.println("Tidak ada data mobil.");
                return;
            }
            
            cetakTabelMobil(mobils);
            System.out.print("Plat Nomor: ");
            String platNomor = scanner.nextLine().trim();
            
            System.out.print("Merk: ");
            String merk = scanner.nextLine().trim();
            
            System.out.print("Tipe: ");
            String tipe = scanner.nextLine().trim();
            
            System.out.print("Harga Sewa per Hari: Rp ");
            double hargaSewa = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("ID Kategori: ");
            int idKategori = Integer.parseInt(scanner.nextLine().trim());
            
            if (controller.tambahMobil(platNomor, merk, tipe, hargaSewa, idKategori)) {
                System.out.println("Mobil berhasil ditambahkan!");
            } else {
                System.out.println("Gagal menambahkan mobil!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Masukkan angka yang valid!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void updateMobil() {
        System.out.print("\n--- Update Mobil ---\nMasukkan ID Mobil: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Mobil mobil = controller.cariMobilById(id);
            
            if (mobil == null) {
                System.out.println("Mobil tidak ditemukan.");
                return;
            }
            
            System.out.println("\nData Saat Ini:");
            System.out.println("Merk: " + mobil.getMerk());
            System.out.println("Tipe: " + mobil.getTipe());
            System.out.println("Harga/Hari: Rp " + String.format("%,.2f", mobil.getHargaSewa()));
            
            System.out.print("\nMerk baru (Enter jika tidak diubah): ");
            String merk = scanner.nextLine().trim();
            if (!merk.isEmpty()) mobil.setMerk(merk);
            
            System.out.print("Tipe baru (Enter jika tidak diubah): ");
            String tipe = scanner.nextLine().trim();
            if (!tipe.isEmpty()) mobil.setTipe(tipe);
            
            System.out.print("Harga baru (Enter jika tidak diubah): ");
            String hargaInput = scanner.nextLine().trim();
            if (!hargaInput.isEmpty()) {
                mobil.setHargaSewa(Double.parseDouble(hargaInput));
            }
            
            if (controller.updateMobil(mobil)) {
                System.out.println("Update mobil berhasil!");
            } else {
                System.out.println("Update mobil gagal!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Masukkan angka yang valid!");
        }
    }
    
    private void hapusMobil() {
        System.out.print("\n--- Hapus Mobil ---\nMasukkan ID Mobil: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Anda yakin? (y/n): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            
            if (confirm.equals("y")) {
                if (controller.hapusMobil(id)) {
                    System.out.println("Mobil berhasil dihapus!");
                } else {
                    System.out.println("Mobil tidak dapat dihapus (sedang disewa atau tidak ditemukan)!");
                }
            } else {
                System.out.println("Operasi dibatalkan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
}

