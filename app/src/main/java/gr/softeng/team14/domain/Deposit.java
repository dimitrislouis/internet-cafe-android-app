package gr.softeng.team14.domain;


public class Deposit extends Transaction {

    public Deposit(double amount) {
        super(amount);
    }

    @Override
    public String getType() {
        return "DEPOSIT";
    }
}