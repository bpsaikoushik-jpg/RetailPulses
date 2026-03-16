package customer;

import java.util.HashMap;

public class CustomerService {

    private HashMap<Integer, Customer> customers = new HashMap<>();

    public void registerCustomer(int id) {
        customers.put(id, new Customer(id));
    }

    public Customer getCustomer(int id) {
        return customers.get(id);
    }
}
