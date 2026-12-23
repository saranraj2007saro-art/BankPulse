package bankpulse;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final List<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1001;

    public Account openAccount(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        Account account = new Account(nextAccountNumber++, name.trim());
        accounts.add(account);
        return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts have been created yet.");
            return;
        }

        System.out.println("\n----- BANK ACCOUNTS -----");
        for (Account account : accounts) {
            account.displayAccount();
        }
    }
}
