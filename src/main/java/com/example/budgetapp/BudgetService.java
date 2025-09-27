package com.example.budgetapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service  // Marks as Spring service
public class BudgetService {

    @Autowired
    private ExpenseRepository expenseRepository;

    private final double MONTHLY_BUDGET = 1000.0;  // Hardcoded budget (change as needed)
    private final int DAYS_IN_MONTH = 30;  // Simplified month length

    // Add a new expense
    public Expense addExpense(Expense expense) {
        expense.setDate(LocalDate.now());  // Auto-set to today
        return expenseRepository.save(expense);
    }

    // Get all expenses (for display)
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Get total spent in the current month
    public double getTotalSpentInMonth(LocalDate today) {
        LocalDate monthStart = today.withDayOfMonth(1);
        LocalDate monthEnd = monthStart.plusDays(DAYS_IN_MONTH - 1);
        List<Expense> monthlyExpenses = expenseRepository.findByDateBetween(monthStart, monthEnd);
        return monthlyExpenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    // Generate prediction
    public String getPrediction(LocalDate today) {
        double totalSpent = getTotalSpentInMonth(today);
        LocalDate monthStart = today.withDayOfMonth(1);
        long daysPassed = ChronoUnit.DAYS.between(monthStart, today) + 1;  // Days so far (inclusive)
        double dailyAverage = (daysPassed > 0) ? totalSpent / daysPassed : 0.0;
        double projectedTotal = dailyAverage * DAYS_IN_MONTH;
        double overspendAmount = projectedTotal - MONTHLY_BUDGET;

        if (overspendAmount <= 0) {
            return "You're on track! Projected total spend: $" + String.format("%.2f", projectedTotal);
        } else {
            // Calculate day when overspend happens
            double remainingToBudget = MONTHLY_BUDGET - totalSpent;
            long daysToOverspend = (long) (remainingToBudget / dailyAverage);
            long overspendDay = daysPassed + daysToOverspend;
            return "At this rate, you will overspend your budget by the " + overspendDay + "th of the month by $" + String.format("%.2f", overspendAmount);
        }
    }
}