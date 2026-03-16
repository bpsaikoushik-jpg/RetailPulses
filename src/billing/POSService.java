package billing;

import analytics.AnalyticsService;
import alert.AlertService;
import catalog.Product;

public class POSService {

    public void completeTransaction(Bill bill,
                                    AnalyticsService analytics,
                                    AlertService alert) {

        System.out.println("Processing Transaction at Counter: " + bill.getCounterNumber());

        // Record counter transaction once per bill
        analytics.recordCounterSale(bill.getCounterNumber());

        for (BillItem item : bill.getItems()) {

            Product p = item.getProduct();
            int qty = item.getQuantity();

            // Update product stock and sales
            p.recordSale(qty);

            // Record product analytics
            analytics.recordSale(p.getBarcode());

            // Check low stock alert
            if (p.isLowStock()) {
                alert.showLowStockAlert(p.getName());
            }
        }

        System.out.println("Transaction Completed at Counter: " + bill.getCounterNumber());
    }
}