package Banking;
import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>();
    private String bankName;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public void addCustomer(String f, String l) {
        customers.add(new Customer(f, l));
    }

    // Search by First Name
    public Customer searchCustomer(String firstName) {
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                return c;
            }
        }
        return null;
    }

    // Delete Customer
    public boolean deleteCustomer(String firstName) {
        Customer c = searchCustomer(firstName);
        if (c != null) {
            customers.remove(c);
            return true;
        }
        return false;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public String getBankName() {
        return bankName;
    }
}