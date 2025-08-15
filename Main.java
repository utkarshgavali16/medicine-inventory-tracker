import java.util.Scanner;

/**
 * Main class - Entry point for Medicine Inventory & Expiry Tracker
 * Console-based application for small pharmacy management
 */
public class Main {
    private static InventoryManager inventoryManager;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("    MEDICINE INVENTORY & EXPIRY TRACKER");
        System.out.println("       Small Pharmacy Management System");
        System.out.println("=================================================");
        
        inventoryManager = new InventoryManager();
        scanner = new Scanner(System.in);
        
        // Add shutdown hook to save data when program exits
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutting down... Saving inventory data...");
            inventoryManager.saveInventoryData();
        }));
        
        showMainMenu();
    }
    
    /**
     * Display main menu and handle user interactions
     */
    private static void showMainMenu() {
        while (true) {
            try {
                System.out.println("\n=== MAIN MENU ===");
                System.out.println("1. Add Medicine");
                System.out.println("2. Search Medicine");
                System.out.println("3. View Inventory Report");
                System.out.println("4. Medicines Near Expiry");
                System.out.println("5. Process Sale");
                System.out.println("6. Update Medicine");
                System.out.println("7. Delete Medicine");
                System.out.println("8. Save Data");
                System.out.println("9. Backup & Export");
                System.out.println("0. Exit");
                System.out.print("\nEnter your choice: ");
                
                String input = scanner.nextLine().trim();
                
                if (input.isEmpty()) {
                    continue;
                }
                
                int choice = Integer.parseInt(input);
                
                switch (choice) {
                    case 1:
                        inventoryManager.addMedicine();
                        break;
                    case 2:
                        inventoryManager.searchMedicines();
                        break;
                    case 3:
                        inventoryManager.displayInventoryReport();
                        break;
                    case 4:
                        inventoryManager.showMedicinesNearExpiry();
                        break;
                    case 5:
                        inventoryManager.processSale();
                        break;
                    case 6:
                        inventoryManager.updateMedicine();
                        break;
                    case 7:
                        inventoryManager.deleteMedicine();
                        break;
                    case 8:
                        inventoryManager.saveInventoryData();
                        break;
                    case 9:
                        showBackupExportMenu();
                        break;
                    case 0:
                        exitApplication();
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 0-9.");
                }
                
                // Pause before showing menu again
                if (choice != 0) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Show backup and export submenu
     */
    private static void showBackupExportMenu() {
        System.out.println("\n=== BACKUP & EXPORT ===");
        System.out.println("1. Create Backup");
        System.out.println("2. Export to CSV");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            switch (choice) {
                case 1:
                    createBackup();
                    break;
                case 2:
                    exportToCSV();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } catch (Exception e) {
            System.err.println("Error in backup/export operation: " + e.getMessage());
        }
    }
    
    /**
     * Create backup of inventory
     */
    private static void createBackup() {
        try {
            FileHandler fileHandler = new FileHandler();
            fileHandler.createBackup();
        } catch (Exception e) {
            System.err.println("Failed to create backup: " + e.getMessage());
        }
    }
    
    /**
     * Export inventory to CSV
     */
    private static void exportToCSV() {
        System.out.print("Enter CSV filename (e.g., inventory_export.csv): ");
        String filename = scanner.nextLine().trim();
        
        if (filename.isEmpty()) {
            filename = "inventory_export.csv";
        }
        
        if (!filename.endsWith(".csv")) {
            filename += ".csv";
        }
        
        try {
            FileHandler fileHandler = new FileHandler();
            fileHandler.exportToCSV(inventoryManager.getInventory().getAllMedicines(), filename);
        } catch (Exception e) {
            System.err.println("Failed to export to CSV: " + e.getMessage());
        }
    }
    
    /**
     * Exit application with proper cleanup
     */
    private static void exitApplication() {
        System.out.println("\nSaving inventory data before exit...");
        inventoryManager.saveInventoryData();
        
        System.out.println("Thank you for using Medicine Inventory & Expiry Tracker!");
        System.out.println("Have a great day!");
        
        inventoryManager.close();
        scanner.close();
        System.exit(0);
    }
    
    /**
     * Display application information
     */
    private static void displayAppInfo() {
        System.out.println("\n=== APPLICATION INFORMATION ===");
        System.out.println("Medicine Inventory & Expiry Tracker v1.0");
        System.out.println("Developed for small pharmacy management");
        System.out.println();
        System.out.println("Features:");
        System.out.println("• Add, update, delete medicines");
        System.out.println("• Search by name or category");
        System.out.println("• Track expiry dates with alerts");
        System.out.println("• Process sales and update stock");
        System.out.println("• Generate inventory reports");
        System.out.println("• Data persistence with backup options");
        System.out.println();
        System.out.println("Core Java concepts used:");
        System.out.println("• Classes and Objects");
        System.out.println("• Collections (ArrayList, HashMap)");
        System.out.println("• File I/O and Serialization");
        System.out.println("• Date handling (LocalDate)");
        System.out.println("• Exception handling");
    }
}
