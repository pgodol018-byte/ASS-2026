package ASS;

import java.util.ArrayList;

public class Order {
	private Customer customer;
    private Employee employee;
    private String documentType;
    private ArrayList<OrderItem> items;

    public Order(Customer customer, Employee employee,
                 String documentType) {

        this.customer = customer;
        this.employee = employee;
        this.documentType = documentType;
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {

        OrderItem item = new OrderItem(product, quantity);
        items.add(item);

        product.reduceStock(quantity);
    }

    public Customer getCustomer() {
        return customer;
    }

    public Employee getEmployee() {
        return employee;
    }

    public String getDocumentType() {
        return documentType;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void printData() {

        System.out.println("\n===== ORDER =====");

        System.out.println("Customer VAT: "
                + customer.getVatNumber());

        System.out.println("Document Type: "
                + documentType);

        System.out.println("Employee: "
                + employee.getName());

        System.out.println("Products:");

        for (OrderItem item : items) {

            System.out.println(
                    item.getProduct().getName()
                    + " | Quantity: "
                    + item.getQuantity()
            );
        }
    }
}
