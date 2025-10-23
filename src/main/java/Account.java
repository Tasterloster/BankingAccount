package main.java;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Account {
    private double balance;
    private String owner;
    private double interestRate;
    private String accountNumber;
    private final ArrayList<Transaction> transactions = new ArrayList<>(); // Create an ArrayList object

    static Locale currentLocale = Locale.getDefault();
    static DateTimeFormatter defaultDateformatter =
            DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
    static NumberFormat currencyFormatter =
            NumberFormat.getCurrencyInstance(currentLocale);

    public Account(String owner, double interestRate, String accountNumber) {
        this.balance = 0;
        this.owner = owner;
        this.interestRate = interestRate;
        setAccountNumber(accountNumber);
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public boolean setBalance(double balance) {
        boolean result = false;
        if (balance >= 0) {
            this.balance = balance;
            result = true;
        }
        return result;
    }

    public boolean setOwner(String owner) {
        boolean result = false;
        if (owner == null) {
            result = false;
        } else {
            this.owner = owner;
            result = true;
        }
        return result;
    }

    public boolean setInterestRate(double interestRate) {
        boolean result = false;
        if (interestRate < 0) {
            return false;
        } else {
            this.interestRate = interestRate;
            result = true;
        }
        return result;
    }

    public void setAccountNumber(String accountNumber) {
        String searchPattern = "\\d{2}.{3}[0-6]{4}";
        Pattern pattern = Pattern.compile(searchPattern);
        Matcher matcher = pattern.matcher(accountNumber);
        boolean validAccountNumber = matcher.find();
        if (validAccountNumber) {
            this.accountNumber = accountNumber;
            System.out.println("valid account number accepted");
        } else {
            this.accountNumber = "Invalid account number";
            System.out.println("Invalid account number");
        }
    }

    public boolean addTransaction(LocalDate date, double amount) {
        Transaction transaction = new Transaction(date, amount, this.balance);
        this.balance += transaction.getAmount();
        transactions.add(transaction);
        return true;
    }

    public String getAllTransaction() {
        return transactions.toString();
    }

    public void getFormatedHeader() {
        String result = "";
        LocalDate date = LocalDate.now();
        String formatted = defaultDateformatter.format(date);
        result += "Date: " + formatted + "\n";
        result += "Account Number: " + getAccountNumber() + ",\s";
        result += "Account Owner: " + getOwner();
        System.out.println(result);
    }

    public void getFormattedAllTransactions() {
        final Object[][] table = new String[transactions.size()+1][];
        double currentInterestRate = 0;

        table[0] = new String[]{"Date","Amount","Balance","Interest"};

        for (int i = 0; i < transactions.size(); i++) {
            currentInterestRate += transactions.get(i).getAmount() * getInterestRate() / 100 * transactions.get(i).getBalanceAfter()/100;
            table[i+1] = new String[]{
                    defaultDateformatter.format(transactions.get(i).getDate()),
                    currencyFormatter.format(transactions.get(i).getAmount()),
                    currencyFormatter.format(transactions.get(i).getBalanceAfter()),
                    currencyFormatter.format(currentInterestRate)
            };
        }

        getFormatedHeader();
        for (final Object[] row : table) {
            System.out.format("%-16s%-16s%-16s%-16s%n", row);
        }
    }
}
