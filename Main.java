import java.util.*;

public class Main {

    static final String Admin_Username = "admin";
    static final String Admin_Password = "admin@123";

    public static void main(String[] args) {

        ArrayList<Customers> customers = new ArrayList<>();
        customers.add(new Customers(1, "Ravi", 5000, 1234));
        customers.add(new Customers(2, "Priya", 7000, 2345));
        customers.add(new Customers(3, "Suresh", 10000, 3456));

        Scanner sc = new Scanner(System.in);

        ArrayList<LoanRequest> loanRequests = new ArrayList<>();

        boolean running = true;
        while (running) {
            System.out.println("\n====== Main Menu ======");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();
            sc.nextLine();

              switch (choice) {
                case 1:
                    if (adminLogin(sc)) {
                        AdminOperations.adminMenu(sc, loanRequests,customers );
                    } else {
                        System.out.println("Invalid admin credentials!");
                    }
                    break;
                case 2:
                    Customers loggedInCustomer = customerLogin(sc, customers);
                    if (loggedInCustomer != null) {
                        CustomerOperations.customerMenu(sc, loggedInCustomer, customers, loanRequests);
                    } else {
                        System.out.println("Invalid name or PIN!");
                    }
                    break;
                case 3:
                    System.out.println("Exiting system. Thank you!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

      static boolean adminLogin(Scanner sc) {
        System.out.print("Enter Admin username: ");
        String username = sc.nextLine();
        System.out.print("Enter Admin password: ");
        String password = sc.nextLine();
        return Admin_Username.equals(username) && Admin_Password.equals(password);
    }

       static Customers customerLogin(Scanner sc, ArrayList<Customers> customers) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your PIN: ");
        int pin = sc.nextInt();
        sc.nextLine(); 

        for (Customers c : customers) {
            if (c.name.equalsIgnoreCase(name) && c.pin == pin) {
                System.out.println("Login successful!");
                return c;
            }
        }
        return null;
    }
}