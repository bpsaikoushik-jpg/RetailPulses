package catalog;

public class Product {
    private String barcode;
    private String name;
    private double price;
    private int stock;
    private int lowStockLimit;
    private int initialStock;
    private int totalSold;

    public Product(String barcode, String name, double price, int stock, int limit) {
        this.barcode = barcode;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.initialStock = stock;   // store initial
        this.lowStockLimit = limit;
        this.totalSold = 0;
    }
    public void recordSale(int qty) {
        this.stock -= qty;
        this.totalSold += qty;
    }
    public int getInitialStock() { return initialStock; }
    public int getTotalSold() { return totalSold; }


    public String getBarcode() { return barcode; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
 
    public void reduceStock(int qty) { stock -= qty; }

    public boolean isLowStock() { return stock <= lowStockLimit; }
}
