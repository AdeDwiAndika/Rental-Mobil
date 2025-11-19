/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.util;

import rentalmobilconsole.controller.RentalSystemController;
import rentalmobilconsole.model.*;
/**
 *
 * @author Adedwi
 */
public class ApplicationTester {
     public static void testAllFunctions() {
        System.out.println("=== TESTING RENTAL MOBIL APP ===\n");
        
        RentalSystemController controller = new RentalSystemController();
        
        // Test 1: Login
        testLogin(controller);
        
        // Test 2: Manajemen Mobil
        testManajemenMobil(controller);
        
        // Test 3: Manajemen Customer
        testManajemenCustomer(controller);
        
        // Test 4: Proses Rental
        testProsesRental(controller);
        
        // Test 5: Laporan
        testLaporan(controller);
        
        System.out.println("\n=== TESTING SELESAI ===");
    }
    
    private static void testLogin(RentalSystemController controller) {
        System.out.println("1. TESTING LOGIN:");
        
        // Test login berhasil
        boolean success = controller.loginAdmin("admin", "admin123");
        System.out.println("   Login admin (berhasil): " + (success ? "SUCCESS" : "FAILED"));
        
        // Test login gagal
        boolean failed = controller.loginAdmin("admin", "wrongpassword");
        System.out.println("   Login admin (gagal): " + (!failed ? "SUCCESS" : "FAILED"));
        
        System.out.println();
    }
    
    private static void testManajemenMobil(RentalSystemController controller) {
        System.out.println("2. TESTING MANAJEMEN MOBIL:");
        
        // Tampilkan mobil tersedia
        var mobilTersedia = controller.tampilkanMobilTersedia();
        System.out.println("   Mobil tersedia: " + mobilTersedia.size() + " unit");
        
        // Cari mobil by ID
        Mobil mobil = controller.cariMobilById(1);
        System.out.println("   Cari mobil ID 1: " + (mobil != null ? mobil.getMerk() + " " + mobil.getTipe() : "NOT FOUND"));
        
        System.out.println();
    }
    
    private static void testManajemenCustomer(RentalSystemController controller) {
        System.out.println("3. TESTING MANAJEMEN CUSTOMER:");
        
        // Tampilkan semua customer
        var semuaCustomer = controller.tampilkanSemuaCustomer();
        System.out.println("   Total customer: " + semuaCustomer.size() + " orang");
        
        // Cari customer by ID
        Customer customer = controller.cariCustomerById(1);
        System.out.println("   Cari customer ID 1: " + (customer != null ? customer.getNama() : "NOT FOUND"));
        
        System.out.println();
    }
    
    private static void testProsesRental(RentalSystemController controller) {
        System.out.println("4. TESTING PROSES RENTAL:");
        
        // Tampilkan rental aktif
        var rentalAktif = controller.tampilkanRentalAktif();
        System.out.println("   Rental aktif: " + rentalAktif.size() + " transaksi");
        
        System.out.println();
    }
    
    private static void testLaporan(RentalSystemController controller) {
        System.out.println("5. TESTING LAPORAN:");
        
        // Test pendapatan bulanan
        double pendapatan = controller.hitungPendapatanBulanan(1, 2024);
        System.out.println("   Pendapatan bulan 1/2024: Rp " + String.format("%,.0f", pendapatan));
        
        // Test top 5 mobil
        var topMobil = controller.getTop5MobilPalingPopuler();
        System.out.println("   Top 5 mobil populer: " + topMobil.size() + " data");
        
        System.out.println();
    }
}
