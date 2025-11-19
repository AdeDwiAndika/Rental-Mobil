package rentalmobilconsole;

import rentalmobilconsole.util.DatabaseInitializer;
import rentalmobilconsole.console.ConsoleUI;

/**
 * Main entry point untuk Aplikasi Rental Mobil Console
 * @author Console Migration
 */
public class ConsoleApp {
    
    public static void main(String[] args) {
        // Handle command line arguments
        if (args.length > 0) {
            if ("initdb".equals(args[0])) {
                initDatabase();
                return;
            }
        }
        
        // Run Console Application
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
