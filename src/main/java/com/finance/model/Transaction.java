package com.finance.model;

import java.time.LocalDate;

public class Transaction {

    private LocalDate date;
    private String category;
    private double amount;

    public Transaction(LocalDate date, String category, double amount) {
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isIncome() {
        return amount > 0;
    }

    public boolean isExpense() {
        return amount < 0;
    }
}
