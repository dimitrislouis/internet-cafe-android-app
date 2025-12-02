package gr.softeng.team14.domain;


public class Withdraw extends Transaction {

    public Withdraw(double amount) {
        super(amount);
    }

    @Override
    public String getType() {
        return "WITHDRAWAL";
    }
}