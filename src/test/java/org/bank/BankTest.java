package org.bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {
    @Test
    // TotalBalance should equal the sum of all added account balances.
    void totalBalance_sumsAccounts() {
        Bank bank = new Bank();
        bank.addAccount(new BankAccount("1", "Alena", 100));
        bank.addAccount(new BankAccount("2", "Bob", 200));

        assertEquals(300, bank.getTotalBalance(), 1e-9);
    }

    @Test
    // addAccount(null) must throw.
    void addAccount_null_throws() {
        Bank bank = new Bank();
        assertThrows(IllegalArgumentException.class, () -> bank.addAccount(null));
    }

    @Test
    // Another totalBalance case (two accounts).
    void totalBalance_twoAccounts() {
        Bank bank = new Bank();
        bank.addAccount(new BankAccount("1", "Alena", 100));
        bank.addAccount(new BankAccount("2", "Bob", 200));
        assertEquals(300, bank.getTotalBalance(), 1e-9);
    }

    @Test
    // Transfer with sufficient balance moves money from 'from' to 'to'.
    void transfer_ok() {
        BankAccount from = new BankAccount("1", "A", 500);
        BankAccount to = new BankAccount("2", "B", 100);

        Bank bank = new Bank();
        bank.transferFunds(from, to, 200);

        assertEquals(300, from.getBalance(), 1e-9);
        assertEquals(300, to.getBalance(), 1e-9);
    }

    @Test
    // Transfer with insufficient balance must throw and keep balances unchanged.
    void transfer_insufficient_throwsAndKeepsBalances() {
        BankAccount from = new BankAccount("1", "A", 100);
        BankAccount to = new BankAccount("2", "B", 100);

        Bank bank = new Bank();

        assertThrows(IllegalArgumentException.class,
            () -> bank.transferFunds(from, to, 200));

        assertEquals(100, from.getBalance(), 1e-9);
        assertEquals(100, to.getBalance(), 1e-9);
    }
}