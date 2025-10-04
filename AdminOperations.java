import java.util.ArrayList;
import java.util.Scanner;

public class AdminOperations {
    public static void adminMenu(Scanner sc, ArrayList<LoanRequest> loanRequests, ArrayList<Customers> customers) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("1. View All Accounts");
            System.out.println("2. View Loan Requests");
            System.out.println("3. Approve Loan");
            System.out.println("4. Reject Loan");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewAllAccounts(customers);
                    break;
                case 2:
                    viewLoanRequests(loanRequests, customers);
                    break;
                case 3:
                    System.out.println("Enter Customer ID to approve Loan: ");
                    int id = sc.nextInt();
                    approveLoan(loanRequests,customers, id);
                    break;
                case 4:
                    System.out.print("Enter Customer ID to reject loan: ");
                    int rejectid = sc.nextInt();
                    rejectLoan(loanRequests, rejectid);
                    break;
                case 5:
                    System.out.println("Exiting Admin Menu...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
                    break;
            }
        }
    }

    public static void viewAllAccounts(ArrayList<Customers> customers) {
        System.out.println("\n--- All Customer Accounts ---");
        for (Customers c : customers) {
            System.out.println("ID: " + c.id + ", Name: " + c.name + ", Balance: " + c.balance);
        }
    }

    public static void viewLoanRequests(ArrayList<LoanRequest> loanRequests, ArrayList<Customers> customers) {
        System.out.println("\n--- Pending Loan Requests ---");
        for (LoanRequest lr : loanRequests) {
            if (lr.status == "Pending") {
                String customerName = customers.stream()
                        .filter(c -> c.id == lr.customerId)
                        .findFirst()
                        .map(c -> c.name)
                        .orElse("Unknown");
                System.out.println("Customer: " + customerName + ", Amount: " + lr.amount + ", Status: " + lr.status);
            }
        }
    }

   public static void approveLoan(ArrayList<LoanRequest> loanRequests, ArrayList<Customers> customers, int customerId) {
    for (LoanRequest lr : loanRequests) {
        if (lr.customerId == customerId && lr.status.equals("Pending")) {
            lr.status = "Approved";
            // Add loan amount to customer balance
            for (Customers c : customers) {
                if (c.id == customerId) {
                    c.balance += lr.amount;
                    System.out.println("Loan Approved! Amount " + lr.amount + " added to " + c.name + "'s balance.");
                    return;
                }
            }
        }
    }
    System.out.println("No pending loan found for this customer.");
}


    public static void rejectLoan(ArrayList<LoanRequest> loanRequests, int customerId) {
        for (LoanRequest lr : loanRequests) {
            if (lr.customerId == customerId && lr.status.equals("Pending")) {
                lr.status = "Rejected";
                System.out.println("Loan Rejected!");
                return;
            }
        }
        System.out.println("No pending loan found for this customer.");

    }

    
}

