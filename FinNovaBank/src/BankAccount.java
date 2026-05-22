public class BankAccount {
    public static void deposit(Customer customer, double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount cannot be negative.");
        }
        customer.setBalance(customer.getBalance() + amount);
    }

    public static void withdraw(Customer customer, double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount cannot be negative.");
        }
        if (amount > customer.getBalance()) {
            throw new InsufficientBalanceException("Cannot withdraw amount greater than balance.");
        }
        customer.setBalance(customer.getBalance() - amount);
    }
}