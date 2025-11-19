/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.controller;

import rentalmobilconsole.dao.AdminDAO;

/**
 *
 * @author Adedwi
 */
public class AdminController {
    private AdminDAO adminDAO;
    
        public AdminController() {
        this.adminDAO = new AdminDAO();
    }
    
    // ==================== AUTHENTICATION METHODS ====================
    
    /**
     * Method untuk login admin
     */
    public boolean loginAdmin(String username, String password) {
        return adminDAO.login(username, password);
    }
    
    
}
