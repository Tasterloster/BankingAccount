package main.java;

import java.time.LocalDate;

public class Transaction {
    private LocalDate date;
    private double amount;
    private double balanceBefore;
    private double balanceAfter ;

    public Transaction(LocalDate date, double amount, double balance) {
        this.date = date;
        this.amount = amount;
        this.balanceBefore = balance;
        this.balanceAfter = balance + amount;
    }
    public String toString(){
        String resultString = "";
        resultString += "date: " + date + "\n";
        resultString += "amount: " + amount + "\n";
        return resultString;
    }

    public double getAmount() {
        return amount;
    }
    public LocalDate getDate() {
        return date;
    }
    public double getBalanceBefore() {
        return balanceBefore;
    }
    public double getBalanceAfter() {
        return balanceAfter;
    }
}
