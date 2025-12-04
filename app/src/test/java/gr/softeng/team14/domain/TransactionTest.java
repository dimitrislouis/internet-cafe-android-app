package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class TransactionTest {

    @Test(expected = IllegalArgumentException.class)
    public void TransactionWithNegativeAmount() {
        new Withdraw(-10.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void TransactionWithZeroAmount() {
        new Deposit(0);
    }

    @Test
    public void positiveWithdrawalAmountWorks(){
        Withdraw withdraw = new Withdraw(10.0);
        assertEquals(10.0,withdraw.getAmount(),0.001);
        assertNotNull(withdraw.getDate());
        assertEquals("WITHDRAWAL",withdraw.getType());
    }

    @Test
    public void positiveDepositAmountWorks(){
        Deposit deposit = new Deposit(55.0);
        assertEquals(55.0,deposit.getAmount(),0.001);
        assertNotNull(deposit.getDate());
        assertEquals("DEPOSIT",deposit.getType());
    }
}