package analytics;

import java.util.*;

public class AnalyticsService {

    // Track product sales
    private HashMap<String, Integer> sales = new HashMap<>();

    // Track counter usage
    private HashMap<Integer, Integer> counterSales = new HashMap<>();


    // Record product sale
    public void recordSale(String barcode) {
        sales.put(barcode, sales.getOrDefault(barcode, 0) + 1);
    }


    // Record counter transaction
    public void recordCounterSale(int counter) {
        counterSales.put(counter,
                counterSales.getOrDefault(counter, 0) + 1);
    }


    // Show Top-K selling products
    public void showTopK(int k) {

        PriorityQueue<Map.Entry<String,Integer>> pq =
                new PriorityQueue<>((a,b)->b.getValue()-a.getValue());

        pq.addAll(sales.entrySet());

        System.out.println("Top " + k + " Selling Products:");

        for (int i = 0; i < k && !pq.isEmpty(); i++) {

            Map.Entry<String,Integer> entry = pq.poll();

            System.out.println("Barcode: " + entry.getKey()
                    + " | Sold: " + entry.getValue());
        }
    }


    // Show counter usage statistics
    public void showCounterStats() {

        System.out.println("\n=== COUNTER USAGE REPORT ===");

        for (Map.Entry<Integer,Integer> entry : counterSales.entrySet()) {

            System.out.println("Counter " + entry.getKey()
                    + " -> Transactions: " + entry.getValue());
        }

        if(counterSales.isEmpty()) {
            System.out.println("No transactions recorded yet.");
        }
    }
    public HashMap<Integer,Integer> getCounterSales() {
        return counterSales;
    }
}