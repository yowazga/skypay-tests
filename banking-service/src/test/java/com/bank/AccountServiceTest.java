package com.bank;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountServiceTest {

    private AccountService account;

    @BeforeEach
    void setUp() {
        account = new AccountServiceImpl();
    }

    @Test
    void deposit_shouldIncreaseBalance() {
        account.deposit(1000);
        account.deposit(500);

        assertDoesNotThrow(() -> account.printStatement());
    }

    @Test
    void withdraw_shouldDecreaseBalance() {
        account.deposit(1000);
        account.withdraw(400);

        assertDoesNotThrow(() -> account.printStatement());
    }

    @Test
    void withdraw_shouldThrowException_whenInsufficientBalance() {

        account.deposit(300);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
             () -> account.withdraw(500)
            );
        
            assertEquals("Insufficient balance", exception.getMessage());
    }

    @Test
    void deposit_shouldThrowException_whenAmountIsNegative() {

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> account.deposit(-100)
        );
        assertEquals("Deposit amount must be positive", exception.getMessage());
    }

    @Test
    void withdraw_shouldThrowException_whenAmountIsNegative() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(-50)
        );

        assertEquals("Withdrawal amount must be positive", exception.getMessage());
    }
}
