/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;
import rentalmobilconsole.dao.CustomerDAO;
import rentalmobilconsole.model.Customer;

/**
 *
 * @author Adedwi
 */
public class CustomerController {
    private CustomerDAO customerDAO;
    
    public CustomerController() {
        this.customerDAO = new CustomerDAO();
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
    
    public boolean hapusCustomer(int idCustomer) {
        try {
            customerDAO.delete(idCustomer);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
