package com.finance.service;

import com.finance.model.FinancialSummary;
import com.finance.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FinancialAnalyticsService {

    public FinancialSummary analyze(List<Transaction> transactions) {
        FinancialSummary summary = new FinancialSummary();

        List<Transaction> income = transactions.stream()
                .filter(Transaction::isIncome)
                .collect(Collectors.toList());

        List<Transaction> expenses = transactions.stream()
                .filter(Transaction::isExpense)
                .collect(Collectors.toList());

        summary.setIncomeTransactions(income);
        summary.setExpenseTransactions(expenses);

        double totalIncome = income.stream().mapToDouble(Transaction::getAmount).sum();
        double totalExpenses = expenses.stream().mapToDouble(Transaction::getAmount).sum();
        double netSavings = totalIncome + totalExpenses;

        summary.setTotalIncome(totalIncome);
        summary.setTotalExpenses(totalExpenses);
        summary.setNetSavings(netSavings);
        summary.setSavingsRate(totalIncome > 0 ? (netSavings / totalIncome) * 100 : 0);
        summary.setTotalTransactions(transactions.size());

        // Spending breakdown by category (positive values)
        Map<String, Double> spendingByCategory = expenses.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        LinkedHashMap::new,
                        Collectors.summingDouble(t -> Math.abs(t.getAmount()))
                ));
        summary.setSpendingByCategory(spendingByCategory);

        // Spending percentages
        double totalSpending = spendingByCategory.values().stream().mapToDouble(Double::doubleValue).sum();
        Map<String, Double> spendingPercentages = new LinkedHashMap<>();
        spendingByCategory.forEach((category, amount) ->
                spendingPercentages.put(category, totalSpending > 0 ? (amount / totalSpending) * 100 : 0));
        summary.setSpendingPercentages(spendingPercentages);

        // Income breakdown
        Map<String, Double> incomeByCategory = income.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        LinkedHashMap::new,
                        Collectors.summingDouble(Transaction::getAmount)
                ));
        summary.setIncomeByCategory(incomeByCategory);

        // Largest expense
        if (!expenses.isEmpty()) {
            Transaction largestExpense = expenses.stream()
                    .min((a, b) -> Double.compare(a.getAmount(), b.getAmount()))
                    .orElse(null);
            if (largestExpense != null) {
                summary.setLargestExpenseCategory(largestExpense.getCategory());
                summary.setLargestExpenseAmount(Math.abs(largestExpense.getAmount()));
            }
        }

        // Largest income
        if (!income.isEmpty()) {
            Transaction largestIncome = income.stream()
                    .max((a, b) -> Double.compare(a.getAmount(), b.getAmount()))
                    .orElse(null);
            if (largestIncome != null) {
                summary.setLargestIncomeCategory(largestIncome.getCategory());
                summary.setLargestIncomeAmount(largestIncome.getAmount());
            }
        }

        return summary;
    }
}
