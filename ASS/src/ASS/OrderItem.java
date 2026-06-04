package ASS;

public class OrderItem {
	private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Invalid quantity.");
        }
    }

    public void printData() {

        System.out.println("\n===== ORDER ITEM =====");
        System.out.println("Product: " + product.getName());
        System.out.println("Quantity: " + quantity);
    }
}
