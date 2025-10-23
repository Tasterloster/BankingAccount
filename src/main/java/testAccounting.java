package main.java;

import java.time.LocalDate;
import java.util.ArrayList;

public class testAccounting {
    public static void main(String[] args) {
        Account acc = new Account("Lucas", 1.5, "78abc3456");

        ArrayList<String> dates = new ArrayList<>();

        dates.add(String.valueOf(LocalDate.now()));
        dates.add(String.valueOf(LocalDate.now()));

        acc.addTransaction(LocalDate.parse(dates.get(0)), 100);
        acc.addTransaction(LocalDate.parse(dates.get(1)), -50);
        acc.getFormattedAllTransactions();
    }
}
