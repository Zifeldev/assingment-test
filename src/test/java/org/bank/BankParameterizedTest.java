package org.bank;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountParamTest {
    @ParameterizedTest
    @CsvSource({
            "100, 50, 150",
            "100, 0.01, 100.01",
            "100, 250.75, 350.75"
    })
    // Deposit: multiple valid inputs and expected balances.
    void deposit_cases(double initial, double deposit, double expected) {
        BankAccount account = new BankAccount("1", "Test", initial);
        account.deposit(deposit);
        assertEquals(expected, account.getBalance(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5})
    // Deposit: invalid amounts must throw and keep the balance unchanged.
    void deposit_invalidAmounts(double amount) {
        BankAccount account = new BankAccount("1", "Test", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(amount));
        assertEquals(100, account.getBalance(), 1e-9);
    }

    @ParameterizedTest
    @CsvSource({
            "500, 100, 400",
            "500, 500, 0"
    })
    // Withdraw: multiple valid inputs and expected balances.
    void withdraw_cases(double initial, double withdraw, double expected) {
        BankAccount account = new BankAccount("1", "Test", initial);
        account.withdraw(withdraw);
        assertEquals(expected, account.getBalance(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5})
    // Withdraw: invalid amounts must throw and keep the balance unchanged.
    void withdraw_invalidAmounts(double withdraw) {
        BankAccount account = new BankAccount("1", "Test", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(withdraw));
        assertEquals(100, account.getBalance(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {100.01, 1000.0})
    // Withdraw: overdraft attempts must throw and keep the balance unchanged.
    void withdraw_overdraftAmounts(double withdraw) {
        BankAccount account = new BankAccount("1", "Test", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(withdraw));
        assertEquals(100, account.getBalance(), 1e-9);
    }
}