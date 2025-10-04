import java.util.ArrayList;
import java.util.Scanner;

public class CustomerOperations {

    public static void customerMenu(Scanner sc, Customers loggedInCustomer,
                                    ArrayList<Customers> customers, ArrayList<LoanRequest> loanRequests) {
        while (true) {
            System.out.println("\n===== Customer Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Apply for Loan");
            System.out.println("6. View Loan Status");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> checkBalance(loggedInCustomer);
                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    double amt = sc.nextDouble();
                    deposit(loggedInCustomer, amt);
                }
                case 3 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double amt = sc.nextDouble();
                    withdraw(loggedInCustomer, amt);
                }
                case 4 -> {
                    sc.nextLine(); // consume newline
                    System.out.print("Enter receiver name: ");
                    String receiverName = sc.nextLine();
                    System.out.print("Enter transfer amount: ");
                    double amt = sc.nextDouble();
                    transferMoney(customers, loggedInCustomer, receiverName, amt);
                }
                case 5 -> {
                    System.out.print("Enter loan amount to apply: ");
                    double amt = sc.nextDouble();
                    applyLoan(loanRequests, loggedInCustomer, amt);
                }
                case 6 -> viewLoanStatus(loanRequests, loggedInCustomer);
                case 7 -> {
                    System.out.println("Exiting Customer Menu...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void checkBalance(Customers c) {
        System.out.println("Your balance: " + c.balance);
    }

    private static void deposit(Customers c, double amount) {
        c.balance += amount;
        System.out.println("Deposited: " + amount + ". New balance: " + c.balance);
    }

    private static void withdraw(Customers c, double amount) {
        if (c.balance >= amount) {
            c.balance -= amount;
            System.out.println("Withdrawn: " + amount + ". New balance: " + c.balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    private static void transferMoney(ArrayList<Customers> customers, Customers sender, String receiverName, double amount) {
        Customers receiver = null;
        for (Customers c : customers) {
            if (c.name.equalsIgnoreCase(receiverName)) {
                receiver = c;
                break;
            }
        }
        if (receiver == null) {
            System.out.println("Receiver not found!");
        } else if (sender.balance < amount) {
            System.out.println("Insufficient balance!");
        } else {
            sender.balance -= amount;
            receiver.balance += amount;
            System.out.println("Transferred " + amount + " to " + receiver.name);
        }
    }

    private static void applyLoan(ArrayList<LoanRequest> loanRequests, Customers c, double amount) {
        loanRequests.add(new LoanRequest(c.id, amount, "Pending"));
        System.out.println("Loan request submitted!");
    }

    private static void viewLoanStatus(ArrayList<LoanRequest> loanRequests, Customers c) {
        System.out.println("Your Loan Requests:");
        boolean found = false;
        for (LoanRequest lr : loanRequests) {
            if (lr.customerId == c.id) {
                System.out.println("Amount: " + lr.amount + ", Status: " + lr.status);
                found = true;
            }
        }
        if (!found) System.out.println("No loan requests found.");
    }
}
