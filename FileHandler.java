import java.io.*;
import java.util.ArrayList;

/**
 * FileHandler class manages data persistence using serialization
 */
public class FileHandler {
    private static final String DATA_DIRECTORY = "data";
    private static final String INVENTORY_FILE = DATA_DIRECTORY + File.separator + "inventory.dat";
    
    public FileHandler() {
        createDataDirectory();
    }
    
    /**
     * Create data directory if it doesn't exist
     */
    private void createDataDirectory() {
        File dataDir = new File(DATA_DIRECTORY);
        if (!dataDir.exists()) {
            if (dataDir.mkdirs()) {
                System.out.println("Data directory created: " + DATA_DIRECTORY);
            } else {
                System.err.println("Failed to create data directory: " + DATA_DIRECTORY);
            }
        }
    }
    
    /**
     * Save medicines to file using serialization
     */
    public void saveMedicines(ArrayList<Medicine> medicines) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(INVENTORY_FILE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(medicines);
            System.out.println("Saved " + medicines.size() + " medicines to " + INVENTORY_FILE);
            
        } catch (IOException e) {
            System.err.println("Error saving medicines to file: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Load medicines from file using deserialization
     */
    @SuppressWarnings("unchecked")
    public ArrayList<Medicine> loadMedicines() throws IOException, ClassNotFoundException {
        File file = new File(INVENTORY_FILE);
        
        if (!file.exists()) {
            System.out.println("Inventory file does not exist. Starting with empty inventory.");
            return new ArrayList<>();
        }
        
        try (FileInputStream fis = new FileInputStream(INVENTORY_FILE);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            ArrayList<Medicine> medicines = (ArrayList<Medicine>) ois.readObject();
            System.out.println("Loaded " + medicines.size() + " medicines from " + INVENTORY_FILE);
            return medicines;
            
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading medicines from file: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Export inventory to CSV format for backup
     */
    public void exportToCSV(ArrayList<Medicine> medicines, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Write CSV header
            writer.println("Name,Batch Number,Quantity,Expiry Date,Price,Category");
            
            // Write medicine data
            for (Medicine medicine : medicines) {
                writer.printf("%s,%s,%d,%s,%.2f,%s%n",
                            medicine.getName(),
                            medicine.getBatchNumber(),
                            medicine.getQuantity(),
                            medicine.getExpiryDate().toString(),
                            medicine.getPrice(),
                            medicine.getCategory());
            }
            
            System.out.println("Inventory exported to " + filename);
            
        } catch (IOException e) {
            System.err.println("Error exporting to CSV: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Create backup of current inventory
     */
    public void createBackup() throws IOException {
        File sourceFile = new File(INVENTORY_FILE);
        if (!sourceFile.exists()) {
            System.out.println("No inventory file to backup.");
            return;
        }
        
        String backupFileName = DATA_DIRECTORY + File.separator + "inventory_backup_" + 
                               java.time.LocalDateTime.now().format(
                                   java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".dat";
        
        try (FileInputStream fis = new FileInputStream(sourceFile);
             FileOutputStream fos = new FileOutputStream(backupFileName)) {
            
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
            
            System.out.println("Backup created: " + backupFileName);
            
        } catch (IOException e) {
            System.err.println("Error creating backup: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check if inventory file exists
     */
    public boolean inventoryFileExists() {
        return new File(INVENTORY_FILE).exists();
    }
    
    /**
     * Get inventory file size
     */
    public long getInventoryFileSize() {
        File file = new File(INVENTORY_FILE);
        return file.exists() ? file.length() : 0;
    }
}
