import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Medicine entity class to represent individual medicine items
 * Implements Serializable for file persistence
 */
public class Medicine implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String batchNumber;
    private int quantity;
    private LocalDate expiryDate;
    private double price;
    private String category;
    
    // Constructor
    public Medicine(String name, String batchNumber, int quantity, LocalDate expiryDate, double price, String category) {
        this.name = name;
        this.batchNumber = batchNumber;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.price = price;
        this.category = category;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getBatchNumber() {
        return batchNumber;
    }
    
    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public LocalDate getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    /**
     * Check if medicine is expired
     */
    public boolean isExpired() {
        return expiryDate.isBefore(LocalDate.now());
    }
    
    /**
     * Check if medicine is near expiry (within specified days)
     */
    public boolean isNearExpiry(int warningDays) {
        return expiryDate.isBefore(LocalDate.now().plusDays(warningDays)) && !isExpired();
    }
    
    /**
     * Get days until expiry
     */
    public long getDaysUntilExpiry() {
        return LocalDate.now().until(expiryDate).getDays();
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return String.format("%-20s | %-15s | %-8d | %-12s | $%-8.2f | %-15s", 
                           name, batchNumber, quantity, expiryDate.format(formatter), price, category);
    }
    
    /**
     * Detailed string representation for display
     */
    public String toDetailedString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        StringBuilder sb = new StringBuilder();
        sb.append("Medicine Details:\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Batch Number: ").append(batchNumber).append("\n");
        sb.append("Quantity: ").append(quantity).append("\n");
        sb.append("Expiry Date: ").append(expiryDate.format(formatter)).append("\n");
        sb.append("Price: $").append(String.format("%.2f", price)).append("\n");
        sb.append("Category: ").append(category).append("\n");
        sb.append("Status: ");
        if (isExpired()) {
            sb.append("EXPIRED");
        } else if (isNearExpiry(30)) {
            sb.append("NEAR EXPIRY (").append(getDaysUntilExpiry()).append(" days left)");
        } else {
            sb.append("GOOD");
        }
        return sb.toString();
    }
}
