/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Admin extends Karyawan{
    private int idAdmin;
    private String username;
    private String password;
    
    public Admin(int idKaryawan, String nama, String alamat, String noTelp, String posisi, String username, String password){
        super(idKaryawan, nama, alamat, noTelp, posisi);
        this.username = username;
        this.password = password;
    }
    
    public String getUsername() { 
        return username; 
    }
    
    public void setUsername(String username) { 
        this.username = username; 
    }
    
    public String getPassword() { 
        return password; 
    }
    
    public void setPassword(String password) { 
        this.password = password; 
    }
    
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
    
    public void manageUser() {
        System.out.println("Admin " + getNama() + " mengelola user");
    }
    
    public void manageMobil() {
        System.out.println("Admin " + getNama() + " mengelola mobil");
    }
    
    @Override
    public String getInfo() {
        return "Admin [Username: " + username + "] " + getNama() + " | Posisi: " + getPosisi();
    }
}
