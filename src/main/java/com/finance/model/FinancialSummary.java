package com.finance.model;

import java.util.List;
import java.util.Map;

public class FinancialSummary {

    private List<Transaction> incomeTransactions;
    private List<Transaction> expenseTransactions;
    private double totalIncome;
    private double totalExpenses;
    private double netSavings;
    private double savingsRate;
    private Map<String, Double> spendingByCategory;
    private Map<String, Double> incomeByCategory;
    private Map<String, Double> spendingPercentages;
    private int totalTransactions;
    private String largestExpenseCategory;
    private double largestExpenseAmount;
    private String largestIncomeCategory;
    private double largestIncomeAmount;

    public List<Transaction> getIncomeTransactions() {
        return incomeTransactions;
    }

    public void setIncomeTransactions(List<Transaction> incomeTransactions) {
        this.incomeTransactions = incomeTransactions;
    }

    public List<Transaction> getExpenseTransactions() {
        return expenseTransactions;
    }

    public void setExpenseTransactions(List<Transaction> expenseTransactions) {
        this.expenseTransactions = expenseTransactions;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(double totalIncome) {
        this.totalIncome = totalIncome;
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public double getAbsoluteTotalExpenses() {
        return Math.abs(totalExpenses);
    }

    public void setTotalExpenses(double totalExpenses) {
        this.totalExpenses = totalExpenses;
    }

    public double getNetSavings() {
        return netSavings;
    }

    public void setNetSavings(double netSavings) {
        this.netSavings = netSavings;
    }

    public double getSavingsRate() {
        return savingsRate;
    }

    public void setSavingsRate(double savingsRate) {
        this.savingsRate = savingsRate;
    }

    public Map<String, Double> getSpendingByCategory() {
        return spendingByCategory;
    }

    public void setSpendingByCategory(Map<String, Double> spendingByCategory) {
        this.spendingByCategory = spendingByCategory;
    }

    public Map<String, Double> getIncomeByCategory() {
        return incomeByCategory;
    }

    public void setIncomeByCategory(Map<String, Double> incomeByCategory) {
        this.incomeByCategory = incomeByCategory;
    }

    public Map<String, Double> getSpendingPercentages() {
        return spendingPercentages;
    }

    public void setSpendingPercentages(Map<String, Double> spendingPercentages) {
        this.spendingPercentages = spendingPercentages;
    }

    public int getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(int totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public String getLargestExpenseCategory() {
        return largestExpenseCategory;
    }

    public void setLargestExpenseCategory(String largestExpenseCategory) {
        this.largestExpenseCategory = largestExpenseCategory;
    }

    public double getLargestExpenseAmount() {
        return largestExpenseAmount;
    }

    public void setLargestExpenseAmount(double largestExpenseAmount) {
        this.largestExpenseAmount = largestExpenseAmount;
    }

    public String getLargestIncomeCategory() {
        return largestIncomeCategory;
    }

    public void setLargestIncomeCategory(String largestIncomeCategory) {
        this.largestIncomeCategory = largestIncomeCategory;
    }

    public double getLargestIncomeAmount() {
        return largestIncomeAmount;
    }

    public void setLargestIncomeAmount(double largestIncomeAmount) {
        this.largestIncomeAmount = largestIncomeAmount;
    }
}
