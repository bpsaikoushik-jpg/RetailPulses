package customer;

public class Customer {
    private int id;
    private int loyaltyPoints;
    		
    public Customer(int id) {
        this.id = id;
        this.loyaltyPoints = 0;
    }

    public void addPoints(int points) {
        loyaltyPoints += points;
    }

    public int getPoints() { return loyaltyPoints; }
}
