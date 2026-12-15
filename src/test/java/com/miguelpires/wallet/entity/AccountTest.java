package com.miguelpires.wallet.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    @Test
    void debit_BalanceReducuctionTest(){
        Account account = new Account("Jorge", new BigDecimal("100"));

        account.debit(new BigDecimal("30.2"));

        assertThat(account.getBalance()).isEqualByComparingTo("69.8");
    }

    @Test
    void debit_amountAboveBalance_throwsExceptionTest() {
        Account account = new Account("Alice", new BigDecimal("100"));

        assertThrows(IllegalStateException.class,
                () -> account.debit(new BigDecimal("150")));
    }

    @Test
    //validateAmount is a private method inside .debit and .credit method
    void validateAmountTransactionPositiveTest(){
        Account account = new Account("Jorge", new BigDecimal("101"));

        assertThrows(IllegalArgumentException.class,
                () -> account.debit(new BigDecimal("-10")));
    }

    @Test
    void nullAccountNameTest() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account(null, new BigDecimal("100")));
    }

    @Test
    void blankAccountNameTest() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account("    ", new BigDecimal("100")));
    }

    @Test
    void minimumBalanceAccountTest() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account("Jorge", new BigDecimal("50")));
    }
}
