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
 */public class RentalSystemController {
    private MobilDAO mobilDAO;
    private CustomerDAO customerDAO;
    private RentalDAO rentalDAO;
    private PembayaranDAO pembayaranDAO;
    private MaintenanceDAO maintenanceDAO;
    private AdminDAO adminDAO;
    
    public RentalSystemController() {
        this.mobilDAO = new MobilDAO();
        this.customerDAO = new CustomerDAO();
        this.rentalDAO = new RentalDAO();
        this.pembayaranDAO = new PembayaranDAO();
        this.maintenanceDAO = new MaintenanceDAO();
        this.adminDAO = new AdminDAO();
    }
    
    // ==================== AUTHENTICATION METHODS ====================
    
    /**
     * Method untuk login admin
     */
    public boolean loginAdmin(String username, String password) {
        return adminDAO.login(username, password);
    }
    
    // ==================== MOBILE METHODS ====================
    
    /**
     * Menampilkan semua mobil yang tersedia
     */
    public List<Mobil> tampilkanMobilTersedia() {
        return mobilDAO.getMobilTersedia();
    }
    
    /**
     * Menampilkan semua mobil (termasuk yang tidak tersedia)
     */
    public List<Mobil> tampilkanSemuaMobil() {
        return mobilDAO.getAll();
    }
    
    /**
     * Mencari mobil berdasarkan ID
     */
    public Mobil cariMobilById(int idMobil) {
        return mobilDAO.findById(idMobil);
    }
    
    /**
     * Menambah mobil baru
     */
    public boolean tambahMobil(String platNomor, String merk, String tipe, 
                              double hargaSewa, int idKategori) {
        try {
            Mobil mobil = new Mobil();
            mobil.setPlatNomor(platNomor);
            mobil.setMerk(merk);
            mobil.setTipe(tipe);
            mobil.setHargaSewa(hargaSewa);
            mobil.setTersedia(true);
            mobil.setIdKategori(idKategori);
            
            mobilDAO.insert(mobil);
            return true;
        } catch (Exception e) {
            System.err.println("Error tambah mobil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Update data mobil
     */
    public boolean updateMobil(Mobil mobil) {
        try {
            mobilDAO.update(mobil);
            return true;
        } catch (Exception e) {
            System.err.println("Error update mobil: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Hapus mobil
     */
    public boolean hapusMobil(int idMobil) {
        try {
            // Cek apakah mobil sedang disewa
            Mobil mobil = mobilDAO.findById(idMobil);
            if (mobil != null && !mobil.isTersedia()) {
                return false; // Mobil sedang disewa, tidak bisa dihapus
            }
            
            mobilDAO.delete(idMobil);
            return true;
        } catch (Exception e) {
            System.err.println("Error hapus mobil: " + e.getMessage());
            return false;
        }
    }
    
    // ==================== CUSTOMER METHODS ====================
    
    /**
     * Menampilkan semua customer
     */
    public List<Customer> tampilkanSemuaCustomer() {
        return customerDAO.getAll();
    }
    
    /**
     * Mencari customer berdasarkan ID
     */
    public Customer cariCustomerById(int idCustomer) {
        return customerDAO.findById(idCustomer);
    }
    
    /**
     * Registrasi customer baru
     */
    public boolean registrasiCustomer(String nama, String alamat, String noTelp, String simNumber) {
        try {
            Customer customer = new Customer(nama, alamat, noTelp);
            customer.setSimNumber(simNumber);
            
            customerDAO.insert(customer);
            return true;
        } catch (Exception e) {
            System.err.println("Error registrasi customer: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Update profile customer
     */
    public boolean updateProfileCustomer(Customer customer) {
        try {
            customerDAO.update(customer);
            return true;
        } catch (Exception e) {
            System.err.println("Error update customer: " + e.getMessage());
            return false;
        }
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
    
    // ==================== PAYMENT METHODS ====================
    
    /**
     * Proses pembayaran rental
     */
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
    
    /**
     * Tampilkan riwayat pembayaran
     */
    public List<Pembayaran> tampilkanRiwayatPembayaran() {
        return pembayaranDAO.getAll();
    }
    
    /**
     * Cari pembayaran by rental ID
     */
    public Pembayaran cariPembayaranByRental(int idRental) {
        return pembayaranDAO.findByRentalId(idRental);
    }
    
    // ==================== MAINTENANCE METHODS ====================
    
    /**
     * Jadwalkan maintenance mobil
     */
    public boolean jadwalMaintenance(int idMobil, Date tanggal, String deskripsi) {
        try {
            Mobil mobil = mobilDAO.findById(idMobil);
            if (mobil == null) {
                System.err.println("Mobil tidak ditemukan");
                return false;
            }
            
            // Jika mobil sedang disewa, tidak bisa dijadwalkan maintenance
            if (!mobil.isTersedia()) {
                System.err.println("Mobil sedang disewa, tidak bisa dijadwalkan maintenance");
                return false;
            }
            
            Maintenance maintenance = new Maintenance();
            maintenance.setIdMobil(idMobil);
            maintenance.setTanggal(tanggal);
            maintenance.setDeskripsi(deskripsi);
            maintenance.setJenis("SCHEDULED");
            maintenance.setStatus("SCHEDULED");
            maintenance.setBiaya(0); // Biaya akan diisi saat maintenance selesai
            
            maintenanceDAO.insert(maintenance);
            
            // Update status mobil menjadi maintenance
            mobil.setTersedia(false);
            mobilDAO.update(mobil);
            
            System.out.println("Maintenance berhasil dijadwalkan");
            return true;
            
        } catch (Exception e) {
            System.err.println("Error jadwal maintenance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Laporan kerusakan mobil
     */
    public boolean laporanKerusakan(int idMobil, String deskripsi) {
        try {
            Maintenance maintenance = new Maintenance();
            maintenance.setIdMobil(idMobil);
            maintenance.setTanggal(new Date());
            maintenance.setDeskripsi(deskripsi);
            maintenance.setJenis("REPAIR");
            maintenance.setStatus("REPORTED");
            maintenance.setBiaya(0);
            
            maintenanceDAO.insert(maintenance);
            
            System.out.println("Laporan kerusakan berhasil disimpan");
            return true;
            
        } catch (Exception e) {
            System.err.println("Error laporan kerusakan: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Selesaikan maintenance
     */
    public boolean selesaikanMaintenance(int idMaintenance, double biaya, String catatan) {
        try {
            Maintenance maintenance = maintenanceDAO.findById(idMaintenance);
            if (maintenance == null) {
                return false;
            }
            
            maintenance.setBiaya(biaya);
            maintenance.setStatus("COMPLETED");
            if (catatan != null && !catatan.isEmpty()) {
                maintenance.setDeskripsi(maintenance.getDeskripsi() + " - " + catatan);
            }
            
            maintenanceDAO.update(maintenance);
            
            // Kembalikan status mobil menjadi tersedia
            Mobil mobil = mobilDAO.findById(maintenance.getIdMobil());
            if (mobil != null) {
                mobil.setTersedia(true);
                mobilDAO.update(mobil);
            }
            
            System.out.println("Maintenance selesai. Biaya: Rp " + biaya);
            return true;
            
        } catch (Exception e) {
            System.err.println("Error selesaikan maintenance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tampilkan semua maintenance
     */
    public List<Maintenance> tampilkanSemuaMaintenance() {
        return maintenanceDAO.getAll();
    }
    
    /**
     * Tampilkan maintenance scheduled
     */
    public List<Maintenance> tampilkanMaintenanceScheduled() {
        return maintenanceDAO.getMaintenanceScheduled();
    }
    
    // ==================== REPORT METHODS ====================
    
    /**
     * Generate laporan pendapatan
     */
    public double hitungPendapatanBulanan(int bulan, int tahun) {
        List<Pembayaran> pembayaranList = pembayaranDAO.getPembayaranByBulan(bulan, tahun);
        double total = 0;
        
        for (Pembayaran p : pembayaranList) {
            if (p.isSuccess()) {
                total += p.getJumlah();
            }
        }
        
        return total;
    }
    
    /**
     * Generate laporan mobil paling populer
     */
    public String mobilPalingPopuler() {
        return rentalDAO.getMobilPalingPopuler();
    }

    // Method tambahan untuk view
    public boolean hapusCustomer(int idCustomer) {
        try {
            customerDAO.delete(idCustomer);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Rental cariRentalById(int id) {
        return rentalDAO.findById(id);
    }

    public Maintenance cariMaintenanceById(int id) {
        return maintenanceDAO.findById(id);
    }

    public List<Map<String, Object>> getTop5MobilPalingPopuler() {
        return rentalDAO.getTop5MobilPalingPopuler();
    }

    public double hitungBiayaMaintenanceBulanan(int bulan, int tahun) {
        // Implementasi sederhana - hitung total biaya maintenance bulan tertentu
        List<Maintenance> maintenanceList = maintenanceDAO.getAll();
        double total = 0;

        for (Maintenance m : maintenanceList) {
            if (m.getTanggal().getMonth() + 1 == bulan && 
                m.getTanggal().getYear() + 1900 == tahun) {
                total += m.getBiaya();
            }
        }

        return total;
    }

    // ==================== CONSOLE CONVENIENCE METHODS ====================
    
    /**
     * Proses pembayaran dengan jumlah custom
     */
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
    
    /**
     * Cari pembayaran by ID
     */
    public Pembayaran cariPembayaranById(int id) {
        return pembayaranDAO.findById(id);
    }
    
    /**
     * Tampilkan semua pembayaran
     */
    public List<Pembayaran> tampilkanSemuaPembayaran() {
        return pembayaranDAO.getAll();
    }
    
    /**
     * Tambah maintenance baru
     */
    public boolean tambahMaintenance(int idMobil, String deskripsi, double biaya, Date tglMaintenace) {
        try {
            Maintenance maintenance = new Maintenance();
            maintenance.setIdMobil(idMobil);
            maintenance.setDeskripsi(deskripsi);
            maintenance.setBiaya(biaya);
            maintenance.setTanggal(tglMaintenace);
            
            maintenanceDAO.insert(maintenance);
            return true;
            
        } catch (Exception e) {
            System.err.println("Error tambah maintenance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tampilkan semua maintenance
     */
    public List<Maintenance> tampilkanSemuaMaintenace() {
        return maintenanceDAO.getAll();
    }
}

