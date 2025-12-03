package gr.softeng.team14.domain;

import java.time.LocalDateTime;

public abstract class Transaction {

    private final double amount;
    private final LocalDateTime date;

    public Transaction(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive.");
        }
        this.amount = amount;
        this.date = LocalDateTime.now();
    }


    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public abstract String getType();

}