package gr.softeng.team14.domain;

import java.util.List;
import java.util.ArrayList;

public class DigitalWallet {
    private double balance;
    private final List<Transaction> transactionList = new ArrayList<>();

    public DigitalWallet(){
        this.balance = 0;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        this.balance += amount;
        transactionList.add(new Deposit(amount));
    }


    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }

        if (amount > this.balance) {
            throw new IllegalStateException("Insufficient funds! Current balance: " + this.balance);
        }
        this.balance -= amount;
        transactionList.add(new Withdraw(amount));
    }


    public double getBalance() {
        return this.balance;
    }

    public List<Transaction> getTransactionList() {
        return this.transactionList;
    }
}