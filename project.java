import java.util.Scanner;

// Custom Exceptions
class InvalidPinException extends Exception {
    public InvalidPinException(String msg) {
        super(msg);
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

// Account class (Encapsulation)
class Account {
    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Enter valid amount");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance");
        }
        balance -= amount;
    }
}

// ATM class
class ATM {
    private static final int PIN = 1234; // static PIN
    private Account account;

    public ATM(Account account) {
        this.account = account;
    }

    public void authenticate(int pin) throws InvalidPinException {
        if (pin != PIN) {
            throw new InvalidPinException("Wrong PIN");
        }
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        account.withdraw(amount);
        System.out.println("Withdraw successful!");
        System.out.println("Remaining Balance: " + account.getBalance());
    }

    public void checkBalance() {
        System.out.println("Balance: " + account.getBalance());
    }
}

// Main class
public class ATMApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account(5000);
        ATM atm = new ATM(acc);

        try {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();
            atm.authenticate(pin);

            int choice;
            do {
                System.out.println("\n1. Withdraw");
                System.out.println("2. Check Balance");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        try {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();
                            atm.withdraw(amt);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 2:
                        atm.checkBalance();
                        break;

                    case 3:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 3);

        } catch (InvalidPinException e) {
            System.out.println("Authentication Failed: " + e.getMessage());
        }

        sc.close();
    }
}