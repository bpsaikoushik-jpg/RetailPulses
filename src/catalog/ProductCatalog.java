package catalog;

import java.util.HashMap;

public class ProductCatalog {

    private HashMap<String, Product> products = new HashMap<>();

    public void addProduct(Product p) {
        products.put(p.getBarcode(), p);
    }

    public Product getProduct(String barcode) {
        return products.get(barcode);
    }
    public HashMap<String, Product> getAllProducts() {
        return products;
    }


public void showAllProductsInfo() {

    System.out.println("\n===== PRODUCT INFORMATION =====");

    for (Product p : products.values()) {

        System.out.println("--------------------------------");
        System.out.println("Name: " + p.getName());
        System.out.println("Barcode: " + p.getBarcode());
        System.out.println("Initial Stock: " + p.getInitialStock());
        System.out.println("Total Sold: " + p.getTotalSold());
        System.out.println("Current Stock: " + p.getStock());
    }

    System.out.println("--------------------------------");
}
}
