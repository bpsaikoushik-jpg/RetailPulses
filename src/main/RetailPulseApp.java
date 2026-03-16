package main;

import java.util.*;
import javax.xml.catalog.Catalog;
import auth.*;
import catalog.*;
import billing.*;
import inventory.*;
import customer.*;
import queue.*;
import analytics.*;
import alert.*;
import error.*;
import report.ProductReportGenerator;


public class RetailPulseApp {

    static Scanner sc = new Scanner(System.in);

    static AuthService authService = new AuthService();
    static ProductCatalog catalog = new ProductCatalog();
    static InventoryService inventoryService = new InventoryService();
    static CustomerService customerService = new CustomerService();
    static QueueManager queueManager = new QueueManager();
    static AnalyticsService analyticsService = new AnalyticsService();
    static AlertService alertService = new AlertService();
    static POSService posService = new POSService();

    public static void main(String[] args) {

        seedData();

        while (true) {
            System.out.println("\n==== RETAILPULSE LOGIN ====");
            System.out.print("Username: ");
            String user = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();

            User loggedUser = authService.login(user, pass);

            if (loggedUser == null) {
                System.out.println("Invalid credentials!");
                continue;
            }

            if (loggedUser.getRole().equals("ADMIN"))
                adminMenu();
            else
                cashierMenu();
        }
    }

    static void adminMenu() {

        while (true) {
        System.out.println("1. Add Product");
        System.out.println("2. View Products Info");
        System.out.println("3. View Top-K Selling");
        System.out.println("4. Generate Product Report (DOC)");
        System.out.println("5. View Counter Usage");
        System.out.println("6. Logout");
        System.out.println("5. Add Counter");
        System.out.println("6. View Counters");
        System.out.println("7. View Counter Usage");
        System.out.println("8. Logout");


            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Enter a number.");
                continue;
            }

            switch (choice) {
            case 1 -> addProduct();
            case 2 -> catalog.showAllProductsInfo();
            case 3 -> analyticsService.showTopK(3);
            case 4 -> ProductReportGenerator.generate(catalog, analyticsService);
            case 5 -> addCounter();
            case 6 -> queueManager.showCounters();
            case 7 -> analyticsService.showCounterStats();
            case 8 -> {
                System.out.println("Logging out...");
                return;
            }

            default -> System.out.println("Invalid choice!");
        }
        }
    }


    static void cashierMenu() {

        while (true) {

            System.out.println("\n--- CASHIER MENU ---");
            System.out.println("1. Start Billing");
            System.out.println("2. Register Customer");
            System.out.println("3. View Products Info");
            System.out.println("4. Logout");

            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> startBilling();
                case 2 -> registerCustomer();
                case 3 -> catalog.showAllProductsInfo();
                case 4 -> {
                    System.out.println("Logging out...");
                    return;  // Back to login screen
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }


    

    static void addProduct() {

        System.out.print("Barcode (type 'back' to return): ");
        String barcode = sc.nextLine();

        if (barcode.equalsIgnoreCase("back"))
            return;

        if (catalog.getProduct(barcode) != null) {
            ErrorHandler.handleDuplicateProduct();
            return;
        }

        System.out.print("Name (type 'back' to return): ");
        String name = sc.nextLine();

        if (name.equalsIgnoreCase("back"))
            return;

        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Stock: ");
        int stock = Integer.parseInt(sc.nextLine());

        System.out.print("Low Stock Limit: ");
        int limit = Integer.parseInt(sc.nextLine());

        Product p = new Product(barcode, name, price, stock, limit);
        catalog.addProduct(p);

        System.out.println("Product Added Successfully.");
    }
    

    static void startBilling() {
    	System.out.print("Enter Counter Number: ");
    	int counter = Integer.parseInt(sc.nextLine());

    	if (!queueManager.isValidCounter(counter)) {
    	    System.out.println("Invalid Counter! Contact Admin.");
    	    return;
    	}

    	Bill bill = new Bill();
    	bill.setCounterNumber(counter);
    	while (true) {

            System.out.print("Scan Barcode (f to finish / type 'back' to cancel): ");
           String barcode = sc.nextLine();

            if (barcode.equalsIgnoreCase("back")) {
                System.out.println("Returning to Cashier Menu...");
                return;
            }	

            if (barcode.equals("f"))
                break;

            Product product = catalog.getProduct(barcode);

            if (product == null) {
                ErrorHandler.handleInvalidBarcode();
                continue;
            }

            System.out.print("Quantity: ");
            int qty;

            try {
                qty = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid quantity!");
                continue;
            }

            if (product.getStock() < qty) {
                ErrorHandler.handleOutOfStock();
                continue;
            }

            bill.addItem(new BillItem(product, qty));
            System.out.println("Item added to bill.");

            System.out.print("Undo last item? (y/n): ");
            String undoChoice = sc.nextLine();

            if (undoChoice.equalsIgnoreCase("y")) {
                bill.undo();
            }
        }

        if (bill.getItems().isEmpty()) {
            System.out.println("No items in bill. Returning to menu.");
            return;
        }

        double total = bill.calculateTotal();
        System.out.println("Total: " + total);

        System.out.print("Complete Transaction? (y/n): ");
        String complete = sc.nextLine();

        if (complete.equalsIgnoreCase("y")) {
            posService.completeTransaction(bill, analyticsService, alertService);
            System.out.println("Transaction Completed.");
        } else {
            System.out.println("Transaction Cancelled.");
        }
    }



    static void registerCustomer() {
        System.out.print("Customer ID: ");
        int id = Integer.parseInt(sc.nextLine());

        customerService.registerCustomer(id);
        System.out.println("Customer Registered.");
    }

    static void seedData() {
        catalog.addProduct(new Product("9001", "Milk", 50, 10, 3));
        catalog.addProduct(new Product("9002", "Rice", 80, 20, 5));
        catalog.addProduct(new Product("9003","Sugar",60,30,5));
    }
    static void addCounter() {

        System.out.print("Enter Counter Number: ");
        int counter = Integer.parseInt(sc.nextLine());

        queueManager.addCounter(counter);
    }
}
	