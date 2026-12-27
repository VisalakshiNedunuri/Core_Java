package com.assignments;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private double balanceAfterTransaction;
    private LocalDateTime dateTime;

    public Transaction(String type, double amount,
                       double balanceAfterTransaction) {
        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.dateTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return "Type: " + type
                + " | Amount: Rs. " + String.format("%.2f", amount)
                + " | Balance: Rs. " + String.format("%.2f", balanceAfterTransaction)
                + " | Date: " + dateTime.format(formatter);
    }
}

