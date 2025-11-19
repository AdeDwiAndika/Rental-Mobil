package rentalmobilconsole.console;

import rentalmobilconsole.controller.CustomerController;
import rentalmobilconsole.model.Customer;
import java.util.List;
import java.util.Scanner;

/**
 * Console UI untuk Kelola Pelanggan
 */
public class PelangganConsole {
    private Scanner scanner;
    private CustomerController controller;
    
    public PelangganConsole(Scanner scanner, CustomerController controller) {
        this.scanner = scanner;
        this.controller = controller;
    }
    
    public void display() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n===== MENU PELANGGAN =====");
            System.out.println("1. Tampilkan Semua Pelanggan");
            System.out.println("2. Cari Pelanggan (by ID)");
            System.out.println("3. Registrasi Pelanggan Baru");
            System.out.println("4. Update Profil Pelanggan");
            System.out.println("5. Kembali ke Menu Utama");
            System.out.print("Pilih (1-5): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    tampilkanSemuaPelanggan();
                    break;
                case "2":
                    cariPelanggan();
                    break;
                case "3":
                    registrasiPelanggan();
                    break;
                case "4":
                    updatePelanggan();
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void tampilkanSemuaPelanggan() {
        System.out.println("\n--- Daftar Semua Pelanggan ---");
        try {
            List<Customer> customers = controller.tampilkanSemuaCustomer();
            
            if (customers == null || customers.isEmpty()) {
                System.out.println("Tidak ada data pelanggan.");
                return;
            }
            
            System.out.println(String.format("%-5s %-20s %-30s %-15s %-15s", 
                "ID", "Nama", "Alamat", "No. Telp", "SIM"));
            System.out.println("===============================================================================");
            
            for (Customer c : customers) {
                System.out.println(String.format("%-5d %-20s %-30s %-15s %-15s", 
                    c.getIdCustomer(), c.getNama(), c.getAlamat(), c.getNoTelp(), 
                    c.getSimNumber() != null ? c.getSimNumber() : "-"));
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void cariPelanggan() {
        System.out.print("\n--- Cari Pelanggan ---\nMasukkan ID Pelanggan: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Customer customer = controller.cariCustomerById(id);
            
            if (customer != null) {
                System.out.println("\nData Ditemukan:");
                System.out.println("ID: " + customer.getIdCustomer());
                System.out.println("Nama: " + customer.getNama());
                System.out.println("Alamat: " + customer.getAlamat());
                System.out.println("No. Telp: " + customer.getNoTelp());
                System.out.println("SIM: " + (customer.getSimNumber() != null ? customer.getSimNumber() : "-"));
            } else {
                System.out.println("Pelanggan dengan ID " + id + " tidak ditemukan.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        }
    }
    
    private void registrasiPelanggan() {
        System.out.println("\n--- Registrasi Pelanggan Baru ---");
        try {
            System.out.print("Nama: ");
            String nama = scanner.nextLine().trim();
            
            System.out.print("Alamat: ");
            String alamat = scanner.nextLine().trim();
            
            System.out.print("No. Telp: ");
            String noTelp = scanner.nextLine().trim();
            
            System.out.print("No. SIM: ");
            String simNumber = scanner.nextLine().trim();
            
            if (controller.registrasiCustomer(nama, alamat, noTelp, simNumber)) {
                System.out.println("Registrasi pelanggan berhasil!");
            } else {
                System.out.println("Registrasi pelanggan gagal!");
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void updatePelanggan() {
        System.out.print("\n--- Update Profil Pelanggan ---\nMasukkan ID Pelanggan: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Customer customer = controller.cariCustomerById(id);
            
            if (customer == null) {
                System.out.println("Pelanggan tidak ditemukan.");
                return;
            }
            
            System.out.println("\nData Saat Ini:");
            System.out.println("Nama: " + customer.getNama());
            System.out.println("Alamat: " + customer.getAlamat());
            System.out.println("No. Telp: " + customer.getNoTelp());
            
            System.out.print("\nNama baru (Enter jika tidak diubah): ");
            String nama = scanner.nextLine().trim();
            if (!nama.isEmpty()) customer.setNama(nama);
            
            System.out.print("Alamat baru (Enter jika tidak diubah): ");
            String alamat = scanner.nextLine().trim();
            if (!alamat.isEmpty()) customer.setAlamat(alamat);
            
            System.out.print("No. Telp baru (Enter jika tidak diubah): ");
            String noTelp = scanner.nextLine().trim();
            if (!noTelp.isEmpty()) customer.setNoTelp(noTelp);
            
            if (controller.updateProfileCustomer(customer)) {
                System.out.println("Update profil berhasil!");
            } else {
                System.out.println("Update profil gagal!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: ID harus berupa angka!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
