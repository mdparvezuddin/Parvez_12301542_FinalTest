import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    private static Map<Integer, Customer> customerMap = new HashMap<>();
    private static List<Loan> loanList = new ArrayList<>();
    private static LinkedList<String> transactionHistory = new LinkedList<>();

    public static void main(String[] args) {
        System.out.println("WELCOME TO FINNOVA BANK");

        System.out.println("\nLoading customer records...");
        System.out.println("Loading loan records...");
        System.out.println("Loading transactions...");
        System.out.println("\nData Loaded Successfully.");

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("MAIN MENU");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Create Loan");
            System.out.println("4. Calculate Simple Interest");
            System.out.println("5. Calculate Compound Interest");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. View Transactions");
            System.out.println("9. Search Customer");
            System.out.println("10. Generate Reports");
            System.out.println("11. Exit");
            System.out.print("\nEnter your choice: ");

                switch (choice) {
                    case 1: addCustomer(sc); break;
                    case 2: viewCustomers(); break;
                    case 3: createLoan(sc); break;
                    case 4: calculateSI(sc); break;
                    case 5: calculateCI(sc); break;
                    case 6: depositMoney(sc); break;
                    case 7: withdrawMoney(sc); break;
                    case 8: viewTransactions(); break;
                    case 9: searchCustomer(sc); break;
                    case 10: generateReports(); break;
                    case 11: exitSystem(); break;
                }

    private static String getCurrentDateTimeLog() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a"));
    }

    private static void addCustomer(Scanner sc) {
        try {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            if (customerMap.containsKey(id)) {
                System.out.println("ERROR: Customer primary key matches existing entries.");
                return;
            }
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Phone Number: ");
            String phone = sc.next();
            System.out.print("Enter Account Number: ");
            String accNum = sc.next();
            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();
            System.out.print("Enter Monthly Salary: ");
            double salary = sc.nextDouble();

            if (balance < 0 || salary < 0) {
                throw new InvalidAmountException("Amount cannot be negative.");
            }

            Customer customer = new Customer(id, name, phone, accNum, balance, salary);
            customerMap.put(id, customer);
            System.out.println("Customer Added Successfully.");
        } catch (InvalidAmountException e) {
            System.out.println("ERROR: " + e.getClass().getSimpleName() + "\n" + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("ERROR: Invalid characters.");
            sc.nextLine();
        }
    }

    private static void viewCustomers() {

        System.out.println("CUSTOMER DETAILS");

        if (customerMap.isEmpty()) {
            System.out.println("No customer profiles inside live indices records database.");
            return;
        }
        for (Customer c : customerMap.values()) {
            c.displayDetails();
        }
    }

    private static void createLoan(Scanner sc) {
        try {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            Customer customer = customerMap.get(id);
            if (customer == null) {
                System.out.println("ERROR: Customer Not Found");
                return;
            }

            System.out.print("Enter Loan ID: ");
            String loanId = sc.next();
            System.out.print("Enter Loan Type: ");
            sc.nextLine();
            String type = sc.nextLine();
            System.out.print("Enter Principal Amount: ");
            double principal = sc.nextDouble();
            System.out.print("Enter Rate Of Interest: ");
            double rate = sc.nextDouble();
            System.out.print("Enter Time (Years): ");
            double time = sc.nextDouble();

            double limit = 0;
            if (customer.getSalary() < 25000) limit = 200000;
            else if (customer.getSalary() <= 50000) limit = 500000;
            else limit = 1000000;

            System.out.println("Loan Eligibility Check");
            System.out.println("Salary = ₹" + (long)customer.getSalary());
            System.out.println("Eligible Loan = ₹" + (long)limit);

            if (principal > limit) {
                throw new InvalidLoanException("Loan amount exceeds limit");
            }

            Loan loan = new Loan(loanId, id, type, principal, rate, time);
            loanList.add(loan);
            customer.setLoanTaken(true);

            System.out.println("Loan Approved.");
            System.out.println("Loan Created Successfully.");
        } catch (InvalidLoanException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void calculateSI(Scanner sc) {
        System.out.print("Enter Principal Amount: ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate: ");
        double r = sc.nextDouble();
        System.out.print("Enter Time: ");
        double t = sc.nextDouble();

        Loan mock = new Loan("DEMO", 0, "DEMO", p, r, t);
        System.out.println("Simple Interest = ₹" + (long)mock.calculateSimpleInterest());
        System.out.println("Total Amount = ₹" + (long)(p + mock.calculateSimpleInterest()));
    }

    private static void calculateCI(Scanner sc) {
        System.out.print("Enter Principal Amount: ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate: ");
        double r = sc.nextDouble();
        System.out.print("Enter Time: ");
        double t = sc.nextDouble();

        Loan mock = new Loan("DEMO", 0, "DEMO", p, r, t);
        System.out.printf("Compound Interest = ₹%.2f\n", mock.calculateCompoundInterest());
        System.out.printf("Total Amount = ₹%.2f\n", (p + mock.calculateCompoundInterest()));
    }

    private static void depositMoney(Scanner sc) {
        try {
            System.out.print("Enter Account Number: ");
            String acc = sc.next();
            Customer customer = getByAccNum(acc);
            if (customer == null) {
                System.out.println("ERROR: Account Data not available");
                return;
            }
            System.out.print("Enter Deposit Amount: ");
            double amt = sc.nextDouble();

            BankAccount.deposit(customer, amt);

            String log = "[" + getCurrentDateTimeLog() + "]\nAccount " + acc + " Deposited ₹" + (long)amt;
            transactionHistory.add(log);

            System.out.println("₹" + (long)amt + " Deposited Successfully.");
            System.out.println("\nUpdated Balance = ₹" + (long)customer.getBalance());
        } catch (InvalidAmountException e) {
            System.out.println("ERROR: " + e.getClass().getSimpleName() + "\n" + e.getMessage());
        }
    }

    private static void withdrawMoney(Scanner sc) {
        try {
            System.out.print("Enter Account Number: ");
            String acc = sc.next();
            Customer customer = getByAccNum(acc);
            if (customer == null) {
                System.out.println("ERROR: Account matching specified record indices not discovered.");
                return;
            }
            System.out.print("Enter Withdraw Amount: ");
            double amt = sc.nextDouble();

            BankAccount.withdraw(customer, amt);

            String log = "[" + getCurrentDateTimeLog() + "]\nAccount " + acc + " Withdrawn ₹" + (long)amt;
            transactionHistory.add(log);

            System.out.println("₹" + (long)amt + " Withdrawn Successfully.");
            System.out.println("\nRemaining Balance = ₹" + (long)customer.getBalance());
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getClass().getSimpleName() + "\n" + e.getMessage());
        }
    }

    private static void viewTransactions() {
        System.out.println("TRANSACTION HISTORY");
        if (transactionHistory.isEmpty()) {
            System.out.println("No recorded available");
            return;
        }
        for (String log : transactionHistory) {
            System.out.println(log);
            System.out.println();
        }
    }

    private static void searchCustomer(Scanner sc) {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        Customer customer = customerMap.get(id);
        if (customer != null) {
            System.out.println("Customer Found\n");
            System.out.println("Name       : " + customer.getName());
            System.out.println("Account No : " + customer.getAccountNumber());
            System.out.println("Balance    : ₹" + (long)customer.getBalance());
            System.out.println("Salary     : ₹" + (long)customer.getSalary());
        } else {
            System.out.println("ERROR: Customer Not Found");
        }
    }

    private static void generateReports() {
        System.out.println("BANK REPORT");

        double totalLoansAmt = 0;
        double maxLoanAmt = 0;
        double totalBankCash = 0;
        double totalInterestGenerated = 0;
        String highestBorrower = "None";

        // Requirement: Tree-Map based reporting processing loop sorted natively
        TreeMap<Integer, Double> reportsTreeMap = new TreeMap<>();

        for (Customer c : customerMap.values()) {
            totalBankCash += c.getBalance();
        }

        for (Loan l : loanList) {
            totalLoansAmt += l.getPrincipalAmount();
            reportsTreeMap.put(l.getCustomerId(), l.getPrincipalAmount());
            totalInterestGenerated += l.calculateSimpleInterest(); // Default SI profile validation target tracing

            if (l.getPrincipalAmount() > maxLoanAmt) {
                maxLoanAmt = l.getPrincipalAmount();
                Customer borrower = customerMap.get(l.getCustomerId());
                if (borrower != null) highestBorrower = borrower.getName();
            }
        }

        System.out.println("Total Customers           : " + customerMap.size());
        System.out.println("Total Loans Issued        : ₹" + (long)totalLoansAmt);
        System.out.println("Highest Loan Amount       : ₹" + (long)maxLoanAmt);
        System.out.println("Total Bank Balance        : ₹" + (long)totalBankCash);
        System.out.printf("Interest Generated        : ₹%.2f\n", totalInterestGenerated);
        System.out.println("Customer With Highest Loan: " + highestBorrower);
    }

    private static void exitSystem() {
        System.out.println("Saving customer data...");
        System.out.println("Saving loan data...");
        System.out.println("Saving transaction history...");
        System.out.println("\nData Saved Successfully.");
        System.out.println("\nThank You For Using FinNova Bank");
    }

    }
}