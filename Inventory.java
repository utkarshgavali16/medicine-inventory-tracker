import java.util.*;
import java.time.LocalDate;

/**
 * Inventory class to manage collection of medicines
 * Uses ArrayList and HashMap for efficient data management
 */
public class Inventory {
    private ArrayList<Medicine> medicines;
    private HashMap<String, ArrayList<Medicine>> categoryMap;
    
    public Inventory() {
        medicines = new ArrayList<>();
        categoryMap = new HashMap<>();
    }
    
    /**
     * Add medicine to inventory
     */
    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
        
        // Update category map
        String category = medicine.getCategory().toLowerCase();
        categoryMap.computeIfAbsent(category, k -> new ArrayList<>()).add(medicine);
    }
    
    /**
     * Remove medicine from inventory
     */
    public boolean removeMedicine(String name, String batchNumber) {
        Iterator<Medicine> iterator = medicines.iterator();
        while (iterator.hasNext()) {
            Medicine medicine = iterator.next();
            if (medicine.getName().equalsIgnoreCase(name) && 
                medicine.getBatchNumber().equalsIgnoreCase(batchNumber)) {
                iterator.remove();
                
                // Update category map
                String category = medicine.getCategory().toLowerCase();
                ArrayList<Medicine> categoryList = categoryMap.get(category);
                if (categoryList != null) {
                    categoryList.remove(medicine);
                    if (categoryList.isEmpty()) {
                        categoryMap.remove(category);
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    /**
     * Search medicines by name
     */
    public ArrayList<Medicine> searchByName(String name) {
        ArrayList<Medicine> results = new ArrayList<>();
        for (Medicine medicine : medicines) {
            if (medicine.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(medicine);
            }
        }
        return results;
    }
    
    /**
     * Search medicines by category
     */
    public ArrayList<Medicine> searchByCategory(String category) {
        ArrayList<Medicine> results = categoryMap.get(category.toLowerCase());
        return results != null ? new ArrayList<>(results) : new ArrayList<>();
    }
    
    /**
     * Get medicines near expiry
     */
    public ArrayList<Medicine> getMedicinesNearExpiry(int warningDays) {
        ArrayList<Medicine> nearExpiry = new ArrayList<>();
        for (Medicine medicine : medicines) {
            if (medicine.isNearExpiry(warningDays) || medicine.isExpired()) {
                nearExpiry.add(medicine);
            }
        }
        // Sort by expiry date (earliest first)
        nearExpiry.sort(Comparator.comparing(Medicine::getExpiryDate));
        return nearExpiry;
    }
    
    /**
     * Get expired medicines
     */
    public ArrayList<Medicine> getExpiredMedicines() {
        ArrayList<Medicine> expired = new ArrayList<>();
        for (Medicine medicine : medicines) {
            if (medicine.isExpired()) {
                expired.add(medicine);
            }
        }
        return expired;
    }
    
    /**
     * Get medicines with low stock
     */
    public ArrayList<Medicine> getLowStockMedicines(int threshold) {
        ArrayList<Medicine> lowStock = new ArrayList<>();
        for (Medicine medicine : medicines) {
            if (medicine.getQuantity() <= threshold) {
                lowStock.add(medicine);
            }
        }
        return lowStock;
    }
    
    /**
     * Update medicine quantity
     */
    public boolean updateMedicineQuantity(String name, String batchNumber, int newQuantity) {
        for (Medicine medicine : medicines) {
            if (medicine.getName().equalsIgnoreCase(name) && 
                medicine.getBatchNumber().equalsIgnoreCase(batchNumber)) {
                medicine.setQuantity(newQuantity);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Process sale - reduce quantity
     */
    public boolean processSale(String name, String batchNumber, int quantitySold) {
        for (Medicine medicine : medicines) {
            if (medicine.getName().equalsIgnoreCase(name) && 
                medicine.getBatchNumber().equalsIgnoreCase(batchNumber)) {
                if (medicine.getQuantity() >= quantitySold) {
                    medicine.setQuantity(medicine.getQuantity() - quantitySold);
                    return true;
                } else {
                    return false; // Insufficient stock
                }
            }
        }
        return false; // Medicine not found
    }
    
    /**
     * Get all medicines
     */
    public ArrayList<Medicine> getAllMedicines() {
        return new ArrayList<>(medicines);
    }
    
    /**
     * Get all categories
     */
    public Set<String> getAllCategories() {
        return new HashSet<>(categoryMap.keySet());
    }
    
    /**
     * Get total count of medicines
     */
    public int getTotalMedicineCount() {
        return medicines.size();
    }
    
    /**
     * Get total inventory value
     */
    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Medicine medicine : medicines) {
            total += medicine.getPrice() * medicine.getQuantity();
        }
        return total;
    }
    
    /**
     * Clear all medicines
     */
    public void clear() {
        medicines.clear();
        categoryMap.clear();
    }
}
