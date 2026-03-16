package billing;

import java.util.*;

public class Bill {

    private ArrayList<BillItem> items = new ArrayList<>();
    private Stack<BillItem> undoStack = new Stack<>();
    
    private int counterNumber;

    public void addItem(BillItem item) {
        items.add(item);
        undoStack.push(item);
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            BillItem last = undoStack.pop();
            items.remove(last);
            System.out.println("Last item removed.");
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (BillItem item : items)
            total += item.getTotal();
        return total;
    }

    public void setCounterNumber(int counterNumber) {
        this.counterNumber = counterNumber;
    }

    public int getCounterNumber() {
        return counterNumber;
    }

    public ArrayList<BillItem> getItems() {
        return items;
    }
}