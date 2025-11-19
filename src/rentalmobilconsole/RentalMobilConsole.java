/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rentalmobilconsole;

import rentalmobilconsole.util.DatabaseInitializer;
import rentalmobilconsole.console.ConsoleUI;

/**
 *
 * @author Adedwi
 */
public class RentalMobilConsole {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Handle command line arguments
        if (args.length > 0) {
            if ("initdb".equals(args[0])) {
                initDatabase();
                return;
            }
        }
        
        // Run Console Application (default)
        try {
            ConsoleUI app = new ConsoleUI();
            app.run();
        } catch (Exception e) {
            System.err.println("Error starting console application: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void initDatabase() {
        try {
            DatabaseInitializer.initializeDatabase();
            System.out.println("Database initialized successfully!");
        } catch (Exception e) {
            System.err.println("Database initialization failed: " + e.getMessage());
        }
    }
}
