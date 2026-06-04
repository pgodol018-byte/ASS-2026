package ASS;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Product> productCatalog = new ArrayList<>();
        ArrayList<Customer> customerCatalog = new ArrayList<>();
        ArrayList<Employee> employeeCatalog = new ArrayList<>();
        ArrayList<Order> orderCatalog = new ArrayList<>();
        ArrayList<SupplierOrder> supplierOrderCatalog = new ArrayList<>();

        // Products
        Product product1 = new Product("Thermometer", "paramedical", 12.50, 80, 30);
        Product product2 = new Product("Shoes", "paramedical", 35.00, 45, 20);
        Product product3 = new Product("Cream", "cosmetic", 18.00, 25, 40);
        Product product4 = new Product("makeup", "cosmetic", 22.00, 60, 25);

        productCatalog.add(product1);
        productCatalog.add(product2);
        productCatalog.add(product3);
        productCatalog.add(product4);

        System.out.println("Products have been created.");

        // Customers
        Customer customer1 = new Customer("Farmakeio Papadopoulou", "Pharmacy", "099845210", "DOY Kalamarias", "OK");
        Customer customer2 = new Customer("Farmakeio Nikolaidis", "Pharmacy", "078632145", "DOY Evosmou", "OK");
        Customer customer3 = new Customer("Georgiou Maria", "Retail", "112233445", "DOY Thessalonikis", "OK");

        customerCatalog.add(customer1);
        customerCatalog.add(customer2);
        customerCatalog.add(customer3);

        System.out.println("Customers have been created.");

        // Employees
        Employee employee1 = new Employee("Antoniou", "Warehouse", "warehouse_user");
        Employee employee2 = new Employee("Eleftheriou", "Customer Service", "service_user");
        Employee employee3 = new Employee("Sotiriou", "Cashier", "cashier_user");
        Employee employee4 = new Employee("Seller1", "Sales", "sales_user");

        employeeCatalog.add(employee1);
        employeeCatalog.add(employee2);
        employeeCatalog.add(employee3);
        employeeCatalog.add(employee4);

        System.out.println("Employees have been created.");

        // Orders
        Order order1 = new Order(customer1, employee4, "Invoice");
        order1.addItem(product1, 10);
        order1.addItem(product3, 5);
        orderCatalog.add(order1);
        System.out.println("Order1 has been created.");

        Order order2 = new Order(customer1, employee4, "Invoice");
        order2.addItem(product2, 8);
        order2.addItem(product4, 12);
        orderCatalog.add(order2);
        System.out.println("Order2 has been created.");

        Order order3 = new Order(customer2, employee4, "Invoice");
        order3.addItem(product3, 20);
        order3.addItem(product4, 10);
        order3.addItem(product1, 6);
        orderCatalog.add(order3);
        System.out.println("Order3 has been created.");

        Order order4 = new Order(customer3, employee3, "Receipt");
        order4.addItem(product1, 1);
        order4.addItem(product4, 2);
        orderCatalog.add(order4);
        System.out.println("Order4 has been created.");

        // Delete order2
        orderCatalog.remove(order2);
        System.out.println("Order2 has been deleted.");

        // Stock check and supplier orders
        for (Product product : productCatalog) {

            if (product.getStockQuantity() < product.getSafetyStock()) {

                SupplierOrder supplierOrder = new SupplierOrder(
                        product,
                        50,
                        "Stock dropped below safety stock limit"
                );

                supplierOrderCatalog.add(supplierOrder);

                System.out.println("Supplier order has been created for product: " + product.getName());
            }
        }

        // Final printing
        System.out.println("\n========== PRODUCT CATALOG ==========");
        for (Product product : productCatalog) {
            product.printData();
        }

        System.out.println("\n========== CUSTOMER CATALOG ==========");
        for (Customer customer : customerCatalog) {
            customer.printData();
        }

        System.out.println("\n========== EMPLOYEE CATALOG ==========");
        for (Employee employee : employeeCatalog) {
            employee.printData();
        }

        System.out.println("\n========== ORDER CATALOG ==========");
        for (Order order : orderCatalog) {
            order.printData();
        }

        System.out.println("\n========== SUPPLIER ORDER CATALOG ==========");
        for (SupplierOrder supplierOrder : supplierOrderCatalog) {
            supplierOrder.printData();
        }
    }
	}


