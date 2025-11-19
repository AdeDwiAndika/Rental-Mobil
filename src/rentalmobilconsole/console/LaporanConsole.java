/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.console;

import rentalmobilconsole.controller.*;
import rentalmobilconsole.model.Rental;
import rentalmobilconsole.model.Pembayaran;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Adedwi
 */

public class LaporanConsole {
    private Scanner scanner;
    private LaporanController laporanController;
    private RentalController rentalController;
    private PembayaranController pembayaranController;
    private SimpleDateFormat dateFormat;
    
    public LaporanConsole(Scanner scanner, LaporanController controller) {
        this.scanner = scanner;
        this.laporanController = controller;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    public void display() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n===== MENU LAPORAN =====");
            System.out.println("1. Laporan Rental");
            System.out.println("2. Laporan Pembayaran");
            System.out.println("3. Laporan Pendapatan");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih (1-4): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    laporanRental();
                    break;
                case "2":
                    laporanPembayaran();
                    break;
                case "3":
                    laporanPendapatan();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void laporanRental() {
        System.out.println("\n--- LAPORAN RENTAL ---");
        try {
            List<Rental> rentals = rentalController.tampilkanSemuaRental();
            
            if (rentals == null || rentals.isEmpty()) {
                System.out.println("Tidak ada data rental.");
                return;
            }
            
            System.out.println("\nTotal Rental: " + rentals.size());
            System.out.println(String.format("%-5s %-10s %-10s %-8s %-12s %-10s", 
                "ID", "Customer", "Mobil", "Hari", "Total (Rp)", "Status"));
            System.out.println("===========================================================================");
            
            double totalPendapatan = 0;
            for (Rental r : rentals) {
                System.out.println(String.format("%-5s %-10s %-10s %-8s %-12s %-10s", 
                    r.getIdRental(), r.getIdCustomer(), r.getIdMobil(), 
                    r.getLamaHari(), r.getTotal(), r.getStatus()));
                totalPendapatan += r.getTotal();
            }
            
            System.out.println("===========================================================================");
            System.out.println("Total Pendapatan: Rp " + String.format("%,.2f", totalPendapatan));
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void laporanPembayaran() {
        System.out.println("\n--- LAPORAN PEMBAYARAN ---");
        try {
            List<Pembayaran> pembayarans = pembayaranController.tampilkanSemuaPembayaran();
            
            if (pembayarans == null || pembayarans.isEmpty()) {
                System.out.println("Tidak ada data pembayaran.");
                return;
            }
            
            System.out.println("\nTotal Pembayaran: " + pembayarans.size());
            System.out.println(String.format("%-5s %-10s %-12s %-15s %-10s", 
                "ID", "Rental", "Jumlah (Rp)", "Tanggal", "Metode"));
            System.out.println("===========================================================================");
            
            double totalPembayaran = 0;
            for (Pembayaran p : pembayarans) {
                System.out.println(String.format("%-5s %-10s %-12s %-15s %-10s", 
                    p.getIdBayar(), p.getIdRental(), p.getJumlah(), 
                    dateFormat.format(p.getTanggal()), p.getMetode()));
                totalPembayaran += p.getJumlah();
            }
            
            System.out.println("===========================================================================");
            System.out.println("Total Pembayaran: Rp " + String.format("%,.2f", totalPembayaran));
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void laporanPendapatan() {
        System.out.println("\n--- LAPORAN PENDAPATAN ---");
        try {
            List<Pembayaran> pembayarans = pembayaranController.tampilkanSemuaPembayaran();
            List<Rental> rentals = rentalController.tampilkanSemuaRental();
            
            double totalRental = 0;
            double totalPembayaran = 0;
            
            if (rentals != null && !rentals.isEmpty()) {
                for (Rental r : rentals) {
                    totalRental += r.getTotal();
                }
            }
            
            if (pembayarans != null && !pembayarans.isEmpty()) {
                for (Pembayaran p : pembayarans) {
                    totalPembayaran += p.getJumlah();
                }
            }
            
            System.out.println("\n==================== RINGKASAN PENDAPATAN ====================");
            System.out.println("Total Rental Aktif: Rp " + String.format("%,.2f", totalRental));
            System.out.println("Total Pembayaran Masuk: Rp " + String.format("%,.2f", totalPembayaran));
            System.out.println("Selisih (Piutang): Rp " + String.format("%,.2f", totalRental - totalPembayaran));
            System.out.println("===========================================================");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

