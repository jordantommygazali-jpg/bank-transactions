package Banking;
import java.util.Scanner;

public class BankSimulation {
    private static Bank myBank = new Bank("Global Digital Bank");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Welcome to " + myBank.getBankName() + " ---");
            System.out.println("1. Admin Portal");
            System.out.println("2. Customer Portal");
            System.out.println("3. Exit System");
            System.out.print("Select Role: ");
            int choice = scanner.nextInt();

            if (choice == 1) adminMenu();
            else if (choice == 2) customerMenu();
            else break;
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Customer\n2. Search Customer\n3. Delete Customer\n4. Display All\n5. Create Account\n6. Back");
            int choice = scanner.nextInt();
            if (choice == 6) break;

            switch (choice) {
                case 1:
                    System.out.print("First Name: "); String f = scanner.next();
                    System.out.print("Last Name: "); String l = scanner.next();
                    myBank.addCustomer(f, l);
                    break;
                case 2:
                    System.out.print("Enter First Name to Search: ");
                    Customer found = myBank.searchCustomer(scanner.next());
                    if (found != null) System.out.println("Found: " + found.getFirstName() + " " + found.getLastName() + (found.getAccount() != null ? " [Account Active]" : " [No Account]"));
                    else System.out.println("Customer not found.");
                    break;
                case 3:
                    System.out.print("Enter Name to Delete: ");
                    if (myBank.deleteCustomer(scanner.next())) System.out.println("Deleted.");
                    else System.out.println("Not found.");
                    break;
                case 4:
                    for (Customer c : myBank.getCustomers()) System.out.println("- " + c.getFirstName() + " " + c.getLastName());
                    break;
                case 5:
                    System.out.print("Enter Customer First Name: ");
                    Customer c = myBank.searchCustomer(scanner.next());
                    if (c != null) {
                        System.out.print("Initial Deposit: ");
                        c.setAccount(new Account(scanner.nextDouble()));
                        System.out.println("Account created.");
                    }
                    break;
            }
        }
    }

    private static void customerMenu() {
        System.out.print("Enter your First Name to login: ");
        Customer current = myBank.searchCustomer(scanner.next());
        if (current == null || current.getAccount() == null) {
            System.out.println("Login failed. No account found.");
            return;
        }

        while (true) {
            System.out.println("\n--- Hello, " + current.getFirstName() + " ---");
            System.out.println("1. Balance Inquiry\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Logout");
            int choice = scanner.nextInt();
            if (choice == 5) break;

            Account acc = current.getAccount();
            switch (choice) {
                case 1: System.out.println("Balance: $" + acc.getBalance()); break;
                case 2: 
                    System.out.print("Amount: "); 
                    acc.deposit(scanner.nextDouble()); 
                    break;
                case 3: 
                    System.out.print("Amount: "); 
                    if (!acc.withdraw(scanner.nextDouble())) System.out.println("Insufficient funds.");
                    break;
                case 4:
                    System.out.print("Transfer to (First Name): ");
                    Customer recipient = myBank.searchCustomer(scanner.next());
                    if (recipient != null && recipient.getAccount() != null) {
                        System.out.print("Amount: ");
                        double amt = scanner.nextDouble();
                        if (acc.withdraw(amt)) {
                            recipient.getAccount().deposit(amt);
                            System.out.println("Transfer successful.");
                        } else System.out.println("Transfer failed.");
                    }
                    break;
            }
        }
    }
}