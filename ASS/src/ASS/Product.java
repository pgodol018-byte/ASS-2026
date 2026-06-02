package ASS;

public class Product {

    private String name;
    private String category;
    private double price;
    private int stockQuantity;
    private int safetyStock;

    public Product(String name, String category, double price,
                   int stockQuantity, int safetyStock) {

        this.name = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.safetyStock = safetyStock;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getSafetyStock() {
        return safetyStock;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void reduceStock(int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        if (quantity > stockQuantity) {
            System.out.println("Not enough stock available for " + name);
            return;
        }

        stockQuantity -= quantity;
    }

    public void addStock(int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        stockQuantity += quantity;
    }

    public void printData() {

        System.out.println("\n===== PRODUCT =====");
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Available Quantity: " + stockQuantity);
        System.out.println("Safety Stock: " + safetyStock);
    }
}