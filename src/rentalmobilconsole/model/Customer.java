/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalmobilconsole.model;

/**
 *
 * @author Adedwi
 */
public class Customer extends Person {
    private int idCustomer;
    private String simNumber;
    
    public Customer(String nama, String alamat, String noTelp){
        super(nama, alamat, noTelp);
    }
    
    public Customer(int idCustomer, String nama, String alamat, String noTelp, String simNumber){
        super(nama, alamat, noTelp);
        this.idCustomer = idCustomer;
        this.simNumber = simNumber;
    }
    
    public int getIdCustomer() {
        return idCustomer; 
    }
    public void setIdCustomer(int idCustomer) {
        this.idCustomer = idCustomer; 
    }
    
    public String getSimNumber() {
        return simNumber; 
    }
    public void setSimNumber(String simNumber) {
        this.simNumber = simNumber; 
    }
    
    public void registrasi() {
        System.out.println("Customer " + nama + " berhasil registrasi");
    }
    
    @Override
    public String getInfo() {
        return "Customer: " + nama + " | SIM: " + simNumber + " | Telp: " + noTelp;
    }
}
