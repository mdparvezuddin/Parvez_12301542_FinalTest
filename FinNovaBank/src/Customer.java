public class Customer extends Person {
    private String accountNumber;
    private double balance;
    private boolean loanTaken;
    private double salary;
// For naya user
    public Customer(int personId, String name, String phoneNumber, String accountNumber, double balance, double salary) {
        super(personId, name, phoneNumber);
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.salary = salary;
        this.loanTaken = false;
    }
//    jab koi existing user hai aur uska details nikalna hai to, same customer method ko overload kar rahe hai
    public Customer(int personId, String name, String phoneNumber, String accountNumber, double balance, double salary, boolean loanTaken) {
        super(personId, name, phoneNumber);
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.salary = salary;
        this.loanTaken = loanTaken;
    }

    @Override
    public void displayDetails() {
        System.out.println("Customer ID : " + personId);
        System.out.println("Name        : " + name);
        System.out.println("Phone       : " + phoneNumber);
        System.out.println("Account No  : " + accountNumber);
        System.out.println("Balance     : ₹" + (long)balance);
        System.out.println("Salary      : ₹" + (long)salary);
        System.out.println("Loan Taken  : " + loanTaken);
    }


    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public boolean isLoanTaken() { return loanTaken; }
    public void setLoanTaken(boolean loanTaken) { this.loanTaken = loanTaken; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}