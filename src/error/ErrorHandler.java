package error;

public class ErrorHandler {

    public static void handleInvalidBarcode() {
        System.out.println("Invalid Barcode!");
    }

    public static void handleOutOfStock() {
        System.out.println("Out of Stock!");
    }

    public static void handleDuplicateProduct() {
        System.out.println("Duplicate Product!");
    }
}
