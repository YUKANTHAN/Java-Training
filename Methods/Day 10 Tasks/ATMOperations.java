import java.util.Scanner;

public class ATMOperations {
    static double balance;
    static Scanner sc = new Scanner(System.in);

    static void displayMenu() {
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
    }

    static void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    static void deposit() {
        double amount = sc.nextDouble();
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    static void withdraw() {
        double amount = sc.nextDouble();
        if (amount > balance) {
                System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    public static void main(String[] args) {
        System.out.println("Enter Balance: ");
        balance = sc.nextDouble();
        int n = sc.nextInt();
        while (n > 0) {
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
            }
        }
    }
}
