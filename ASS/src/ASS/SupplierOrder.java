package ASS;

public class SupplierOrder {
	 private Product product;
	    private int quantity;
	    private String reason;

	    public SupplierOrder(Product product, int quantity, String reason) {

	        this.product = product;
	        this.quantity = quantity;
	        this.reason = reason;
	    }

	    public Product getProduct() {
	        return product;
	    }

	    public int getQuantity() {
	        return quantity;
	    }

	    public String getReason() {
	        return reason;
	    }

	    public void printData() {

	        System.out.println("\n===== SUPPLIER ORDER =====");
	        System.out.println("Product: " + product.getName());
	        System.out.println("Quantity: " + quantity);
	        System.out.println("Reason: " + reason);
	    }
}
