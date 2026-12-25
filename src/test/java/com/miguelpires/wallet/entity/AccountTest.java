package com.miguelpires.wallet.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static com.miguelpires.wallet.entity.Account.MIN_INITIAL_BALANCE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    @Test
    void debit_BalanceReducuctionTest(){
        Account account = new Account("Jorge",MIN_INITIAL_BALANCE);
        account.debit(new BigDecimal("30.2"));

        assertThat(account.getBalance()).isEqualByComparingTo("69.8");
    }

    @Test
    void debit_amountAboveBalance_throwsExceptionTest() {
        Account account = new Account("Alice", MIN_INITIAL_BALANCE);

        assertThrows(IllegalStateException.class,
                () -> account.debit(new BigDecimal("150")));
    }

    @Test
    //validateAmount is a private method inside .debit and .credit method
    void validateAmountTransactionPositiveTest(){
        Account account = new Account("Jorge", MIN_INITIAL_BALANCE);

        assertThrows(IllegalArgumentException.class,
                () -> account.debit(new BigDecimal("-10")));
    }

    @Test
    void creditAmountIncreasesBalance(){
        Account account = new Account("Jorge", MIN_INITIAL_BALANCE);
        account.credit(new BigDecimal("40"));

        assertThat(account.getBalance()).isEqualByComparingTo("140");
    }

    @Test
    void nullAccountNameTest() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account(null, MIN_INITIAL_BALANCE));
    }

    @Test
    void blankAccountNameTest() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account("    ", MIN_INITIAL_BALANCE));
    }

    @Test
    void minimumBalanceAccountTest() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account("Jorge", new BigDecimal("50")));
    }
}
