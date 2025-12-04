package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class DigitalWalletTest {
    private DigitalWallet dw;

    @Before
    public void setUp() throws Exception {
        dw = new DigitalWallet();
    }

    @Test
    public void checkEmptyTransactionList(){
        assertTrue(dw.getTransactionList().isEmpty());
    }

    @Test
    public void negativeDeposit(){
        assertThrows(IllegalArgumentException.class, ()->dw.deposit(-10.0));
    };

    @Test
    public void zeroWithdrawal(){
        assertThrows(IllegalArgumentException.class, ()->dw.withdraw(0));
    };

    @Test
    public void checkDeposit(){
        dw.deposit(25.0);
        assertEquals(25.0,dw.getBalance(),0.001);

    }

    @Test
    public void withdrawalWithSmallAmount(){
        dw.deposit(10);
        dw.deposit(5);
        assertThrows(IllegalStateException.class, ()-> dw.withdraw(20));
    }

    @Test
    public void checkWithdrawal(){
        dw.deposit(100.0);
        dw.withdraw(20.5);
        assertEquals(79.5,dw.getBalance(),0.0001);
    }

    @Test
    public void checkTransactionList(){
        dw.deposit(20);
        dw.deposit(50);
        dw.withdraw(20);
        dw.withdraw(50);
        assertTrue(dw.getTransactionList().size() == 4);
        assertTrue(dw.getTransactionList().get(1).getType() == "DEPOSIT");
    }
}