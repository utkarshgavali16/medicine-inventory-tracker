import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * InventoryManager class handles business logic and user interactions
 */
public class InventoryManager {
    private Inventory inventory;
    private FileHandler fileHandler;
    private Scanner scanner;
    private static final int DEFAULT_WARNING_DAYS = 30;
    private static final int DEFAULT_LOW_STOCK_THRESHOLD = 10;
    
    public InventoryManager() {
        inventory = new Inventory();
        fileHandler = new FileHandler();
        scanner = new Scanner(System.in);
        loadInventoryData();
    }
    
    /**
     * Load inventory data from file
     */
    private void loadInventoryData() {
        try {
            ArrayList<Medicine> medicines = fileHandler.loadMedicines();
            for (Medicine medicine : medicines) {
                inventory.addMedicine(medicine);
            }
            System.out.println("Inventory data loaded successfully.");
        } catch (Exception e) {
            System.out.println("No previous inventory data found or error loading data: " + e.getMessage());
        }
    }
    
    /**
     * Save inventory data to file
     */
    public void saveInventoryData() {
        try {
            fileHandler.saveMedicines(inventory.getAllMedicines());
            System.out.println("Inventory data saved successfully.");
        } catch (Exception e) {
            System.err.println("Error saving inventory data: " + e.getMessage());
        }
    }
    
    /**
     * Add new medicine to inventory
     */
    public void addMedicine() {
        try {
            System.out.println("\n=== Add New Medicine ===");
            
            System.out.print("Enter medicine name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter batch number: ");
            String batchNumber = scanner.nextLine().trim();
            
            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Enter expiry date (dd-MM-yyyy): ");
            String expiryDateStr = scanner.nextLine().trim();
            LocalDate expiryDate = LocalDate.parse(expiryDateStr, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            
            System.out.print("Enter price: $");
            double price = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Enter category: ");
            String category = scanner.nextLine().trim();
            
            Medicine medicine = new Medicine(name, batchNumber, quantity, expiryDate, price, category);
            inventory.addMedicine(medicine);
            
            System.out.println("Medicine added successfully!");
            
        } catch (DateTimeParseException e) {
            System.err.println("Invalid date format. Please use dd-MM-yyyy format.");
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format. Please enter valid numbers.");
        } catch (Exception e) {
            System.err.println("Error adding medicine: " + e.getMessage());
        }
    }
    
    /**
     * Search medicines
     */
    public void searchMedicines() {
        System.out.println("\n=== Search Medicines ===");
        System.out.println("1. Search by name");
        System.out.println("2. Search by category");
        System.out.print("Choose search option: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            ArrayList<Medicine> results = new ArrayList<>();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter medicine name to search: ");
                    String name = scanner.nextLine().trim();
                    results = inventory.searchByName(name);
                    break;
                case 2:
                    System.out.print("Enter category to search: ");
                    String category = scanner.nextLine().trim();
                    results = inventory.searchByCategory(category);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    return;
            }
            
            if (results.isEmpty()) {
                System.out.println("No medicines found matching your search criteria.");
            } else {
                displayMedicineList(results, "Search Results");
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Invalid input. Please enter a valid number.");
        }
    }
    
    /**
     * Show medicines near expiry
     */
    public void showMedicinesNearExpiry() {
        System.out.print("\nEnter warning days (default 30): ");
        String input = scanner.nextLine().trim();
        int warningDays = input.isEmpty() ? DEFAULT_WARNING_DAYS : Integer.parseInt(input);
        
        ArrayList<Medicine> nearExpiry = inventory.getMedicinesNearExpiry(warningDays);
        
        if (nearExpiry.isEmpty()) {
            System.out.println("No medicines near expiry within " + warningDays + " days.");
        } else {
            displayMedicineList(nearExpiry, "Medicines Near Expiry (within " + warningDays + " days)");
        }
    }
    
    /**
     * Update stock after sale
     */
    public void processSale() {
        System.out.println("\n=== Process Sale ===");
        
        try {
            System.out.print("Enter medicine name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter batch number: ");
            String batchNumber = scanner.nextLine().trim();
            
            System.out.print("Enter quantity sold: ");
            int quantitySold = Integer.parseInt(scanner.nextLine().trim());
            
            if (inventory.processSale(name, batchNumber, quantitySold)) {
                System.out.println("Sale processed successfully!");
            } else {
                System.out.println("Sale failed. Either medicine not found or insufficient stock.");
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Invalid quantity format. Please enter a valid number.");
        } catch (Exception e) {
            System.err.println("Error processing sale: " + e.getMessage());
        }
    }
    
    /**
     * Display inventory report
     */
    public void displayInventoryReport() {
        System.out.println("\n=== Inventory Report ===");
        
        ArrayList<Medicine> allMedicines = inventory.getAllMedicines();
        if (allMedicines.isEmpty()) {
            System.out.println("No medicines in inventory.");
            return;
        }
        
        displayMedicineList(allMedicines, "All Medicines");
        
        System.out.println("\n--- Summary ---");
        System.out.println("Total medicines: " + inventory.getTotalMedicineCount());
        System.out.println("Total inventory value: $" + String.format("%.2f", inventory.getTotalInventoryValue()));
        System.out.println("Categories: " + inventory.getAllCategories());
        
        // Show expired medicines
        ArrayList<Medicine> expired = inventory.getExpiredMedicines();
        if (!expired.isEmpty()) {
            System.out.println("\n⚠️  EXPIRED MEDICINES: " + expired.size());
            for (Medicine medicine : expired) {
                System.out.println("  - " + medicine.getName() + " (Batch: " + medicine.getBatchNumber() + ")");
            }
        }
        
        // Show low stock medicines
        ArrayList<Medicine> lowStock = inventory.getLowStockMedicines(DEFAULT_LOW_STOCK_THRESHOLD);
        if (!lowStock.isEmpty()) {
            System.out.println("\n⚠️  LOW STOCK MEDICINES (≤" + DEFAULT_LOW_STOCK_THRESHOLD + "): " + lowStock.size());
            for (Medicine medicine : lowStock) {
                System.out.println("  - " + medicine.getName() + " (Quantity: " + medicine.getQuantity() + ")");
            }
        }
    }
    
    /**
     * Update medicine details
     */
    public void updateMedicine() {
        System.out.println("\n=== Update Medicine ===");
        
        try {
            System.out.print("Enter medicine name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter batch number: ");
            String batchNumber = scanner.nextLine().trim();
            
            System.out.print("Enter new quantity: ");
            int newQuantity = Integer.parseInt(scanner.nextLine().trim());
            
            if (inventory.updateMedicineQuantity(name, batchNumber, newQuantity)) {
                System.out.println("Medicine quantity updated successfully!");
            } else {
                System.out.println("Medicine not found.");
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Invalid quantity format. Please enter a valid number.");
        } catch (Exception e) {
            System.err.println("Error updating medicine: " + e.getMessage());
        }
    }
    
    /**
     * Delete medicine from inventory
     */
    public void deleteMedicine() {
        System.out.println("\n=== Delete Medicine ===");
        
        System.out.print("Enter medicine name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter batch number: ");
        String batchNumber = scanner.nextLine().trim();
        
        if (inventory.removeMedicine(name, batchNumber)) {
            System.out.println("Medicine deleted successfully!");
        } else {
            System.out.println("Medicine not found.");
        }
    }
    
    /**
     * Display list of medicines in formatted table
     */
    private void displayMedicineList(ArrayList<Medicine> medicines, String title) {
        System.out.println("\n=== " + title + " ===");
        System.out.println("Total: " + medicines.size());
        System.out.println();
        System.out.printf("%-20s | %-15s | %-8s | %-12s | %-9s | %-15s%n", 
                         "Name", "Batch No.", "Quantity", "Expiry Date", "Price", "Category");
        System.out.println("-------------------------------------------------------------------------------------");
        
        for (Medicine medicine : medicines) {
            System.out.println(medicine.toString());
        }
    }
    
    /**
     * Get inventory instance for external access
     */
    public Inventory getInventory() {
        return inventory;
    }
    
    /**
     * Close resources
     */
    public void close() {
        scanner.close();
    }
}
