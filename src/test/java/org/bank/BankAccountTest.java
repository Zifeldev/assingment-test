package org.bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    @Test
    // Creating an account with a positive initialBalance sets the balance.
    void ctor_setsInitialBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        assertEquals(100.0, account.getBalance(), 1e-9);
    }

    @Test
    // Creating an account with a negative initialBalance must throw.
    void ctor_negativeInitialBalance_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("1", "Alice", -0.01));
    }

    @Test
    // Deposit with a positive amount increases the balance.
    void deposit_ok_increasesBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance(), 1e-9);
    }

    @Test
    // Deposit with zero must throw and keep the balance unchanged.
    void deposit_zero_throwsAndKeepsBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
        assertEquals(100.0, account.getBalance(), 1e-9);
    }

    @Test
    // Deposit with a negative amount must throw and keep the balance unchanged.
    void deposit_negative_throwsAndKeepsBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-1.0));
        assertEquals(100.0, account.getBalance(), 1e-9);
    }

    @Test
    // Withdraw with a valid amount reduces the balance.
    void withdraw_ok_reducesBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        account.withdraw(30.0);
        assertEquals(70.0, account.getBalance(), 1e-9);
    }

    @Test
    // Withdrawing the full balance leaves zero.
    void withdraw_allFunds_setsZero() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        account.withdraw(100.0);
        assertEquals(0.0, account.getBalance(), 1e-9);
    }

    @Test
    // Withdrawing more than the balance must throw and keep the balance unchanged.
    void withdraw_overdraft_throwsAndKeepsBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(100.01));
        assertEquals(100.0, account.getBalance(), 1e-9);
    }

    @Test
    // Withdraw with zero/negative amount must throw and keep the balance unchanged.
    void withdraw_nonPositive_throwsAndKeepsBalance() {
        BankAccount account = new BankAccount("1", "Alice", 100.0);

        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-5.0));

        assertEquals(100.0, account.getBalance(), 1e-9);
    }
}