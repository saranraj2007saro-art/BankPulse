package bankpulse;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                System.out.print("Enter your choice: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid menu number.");
                    scanner.nextLine();
                    continue;
                }

                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the remaining newline.

                switch (choice) {
                    case 1 -> openAccount(scanner, bank);
                    case 2 -> deposit(scanner, bank);
                    case 3 -> withdraw(scanner, bank);
                    case 4 -> bank.listAccounts();
                    case 5 -> {
                        running = false;
                        System.out.println("Thank you for using BankPulse. Goodbye!");
                    }
                    default -> System.out.println("Invalid choice. Please select 1 to 5.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n========== BANKPULSE ==========");
        System.out.println("1. Open Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. List Accounts");
        System.out.println("5. Exit");
    }

    private static void openAccount(Scanner scanner, Bank bank) {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        Account account = bank.openAccount(name);
        if (account == null) {
            System.out.println("Name cannot be empty. Account was not created.");
        } else {
            System.out.println("Account created successfully!");
            System.out.println("Your account number is: " + account.getAccountNumber());
        }
    }

    private static void deposit(Scanner scanner, Bank bank) {
        Account account = getAccount(scanner, bank);
        if (account == null) {
            return;
        }

        Double amount = readAmount(scanner, "Enter deposit amount: ");
        if (amount == null) {
            return;
        }

        if (account.deposit(amount)) {
            System.out.printf("Deposit successful. Current balance: %.2f%n",
                    account.getBalance());
        }
    }

    private static void withdraw(Scanner scanner, Bank bank) {
        Account account = getAccount(scanner, bank);
        if (account == null) {
            return;
        }

        Double amount = readAmount(scanner, "Enter withdrawal amount: ");
        if (amount == null) {
            return;
        }

        if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful. Current balance: %.2f%n",
                    account.getBalance());
        }
    }

    private static Account getAccount(Scanner scanner, Bank bank) {
        System.out.print("Enter account number: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid account number.");
            scanner.nextLine();
            return null;
        }

        int accountNumber = scanner.nextInt();
        scanner.nextLine();

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    private static Double readAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);

        if (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid amount.");
            scanner.nextLine();
            return null;
        }

        double amount = scanner.nextDouble();
        scanner.nextLine();
        return amount;
    }
}
