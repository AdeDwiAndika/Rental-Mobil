/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.console;

import rentalmobilconsole.controller.*;
import java.util.Scanner;

/**
 *
 * @author Adedwi
 */

public class ConsoleUI {
    private Scanner scanner;
    private AdminController adminController;
    private CustomerController customerController;
    private LaporanController laporanController;
    private MaintenanceController maintenanceController;
    private MobilController mobilController;
    private PembayaranController pembayaranController;
    private RentalController rentalController;
    private String currentUsername;
    private boolean isLoggedIn;
    
    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.adminController = new AdminController();
        this.customerController = new CustomerController();
        this.laporanController = new LaporanController();
        this.maintenanceController = new MaintenanceController();
        this.mobilController = new MobilController();
        this.pembayaranController = new PembayaranController();
        this.rentalController = new RentalController();
        this.isLoggedIn = false;
    }
    
    public void run() {
        System.out.println("\n====================================");
        System.out.println("  APLIKASI RENTAL MOBIL - CONSOLE  ");
        System.out.println("====================================\n");
        
        // Login dulu
        if (!login()) {
            System.out.println("Login gagal. Program selesai.");
            return;
        }
        
        // Main menu
        mainMenu();
    }
    
    private boolean login() {
        System.out.println("--- LOGIN ---");
        int attempts = 0;
        
        while (attempts < 3) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();
            
            if (adminController.loginAdmin(username, password)) {
                System.out.println("Login berhasil!\n");
                this.currentUsername = username;
                this.isLoggedIn = true;
                return true;
            } else {
                attempts++;
                System.out.println("Login gagal. Sisa percobaan: " + (3 - attempts) + "\n");
            }
        }
        
        return false;
    }
    
    private void mainMenu() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n====== MENU UTAMA ======");
            System.out.println("1. Kelola Pelanggan");
            System.out.println("2. Kelola Mobil");
            System.out.println("3. Transaksi Rental");
            System.out.println("4. Kelola Pembayaran");
            System.out.println("5. Kelola Perawatan");
            System.out.println("6. Lihat Laporan");
            System.out.println("7. Logout");
            System.out.print("Pilih menu (1-7): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    menuPelanggan();
                    break;
                case "2":
                    menuMobil();
                    break;
                case "3":
                    menuRental();
                    break;
                case "4":
                    menuPembayaran();
                    break;
                case "5":
                    menuPeawatan();
                    break;
                case "6":
                    menuLaporan();
                    break;
                case "7":
                    System.out.println("Anda telah logout. Terima kasih!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        
        scanner.close();
    }
    
    private void menuPelanggan() {
        PelangganConsole pelangganUI = new PelangganConsole(scanner, customerController);
        pelangganUI.display();
    }
    
    private void menuMobil() {
        MobilConsole mobilUI = new MobilConsole(scanner, mobilController);
        mobilUI.display();
    }
    
    private void menuRental() {
        RentalConsole rentalUI = new RentalConsole(scanner, rentalController);
        rentalUI.display();
    }
    
    private void menuPembayaran() {
        PembayaranConsole pembayaranUI = new PembayaranConsole(scanner, pembayaranController);
        pembayaranUI.display();
    }
    
    private void menuPeawatan() {
        PerawatanConsole perawatanUI = new PerawatanConsole(scanner, maintenanceController);
        perawatanUI.display();
    }
    
    private void menuLaporan() {
        LaporanConsole laporanUI = new LaporanConsole(scanner, laporanController);
        laporanUI.display();
    }
}

