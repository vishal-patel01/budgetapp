package com.example.budgetapp;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class ExpenseController {

    @Autowired
    private ExpenseRepository expenseRepository;

    @GetMapping("/")
    public String home(Model model) {
        List<Expense> expenses = expenseRepository.findAll();
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        String prediction = calculatePrediction(expenses, total);
        model.addAttribute("expenses", expenses);
        model.addAttribute("total", total);
        model.addAttribute("prediction", prediction);
        model.addAttribute("expense", new Expense());  // For form binding
        // Add categories for dropdown in form
        model.addAttribute("categories", List.of("Food", "Rent", "Transport", "Entertainment", "Other"));
        return "index";  // Thymeleaf template name
    }

    @PostMapping("/add")
    public String addExpense(@Valid @ModelAttribute Expense expense, BindingResult result, Model model) {
        if (result.hasErrors()) {
            // Reload data on error
            List<Expense> expenses = expenseRepository.findAll();
            double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
            model.addAttribute("expenses", expenses);
            model.addAttribute("total", total);
            model.addAttribute("prediction", calculatePrediction(expenses, total));
            // Re-add categories for form
            model.addAttribute("categories", List.of("Food", "Rent", "Transport", "Entertainment", "Other"));
            return "index";
        }
        expense.setDate(LocalDate.now());  // Auto-set date
        // Category binds from form (defaults to "Other" in Expense entity if not selected)
        expenseRepository.save(expense);
        return "redirect:/";  // Reload home
    }

    private String calculatePrediction(List<Expense> expenses, double total) {
        // Base prediction (total-based)
        String basePrediction;
        if (total < 1000) {
            basePrediction = "✅ You're on track! Projected total spend: $" + String.format("%.2f", total);
        } else {
            LocalDate now = LocalDate.now();
            int daysPassed = now.getDayOfMonth();
            double dailyAvg = total / daysPassed;
            int daysInMonth = now.lengthOfMonth();
            double projected = dailyAvg * daysInMonth;
            double overspend = projected - 1000;
            int overspendDay = (int) ((1000 / dailyAvg) + 1);  // Approx day of overspend
            basePrediction = "⚠️ Warning: At this rate, you will overspend your $1000 budget by the " + 
                             overspendDay + "th of the month by $" + String.format("%.2f", overspend);
        }

        // Category-specific enhancements (group by category)
        if (!expenses.isEmpty()) {
            Map<String, Double> categoryTotals = expenses.stream()
                    .collect(Collectors.groupingBy(Expense::getCategory, 
                            Collectors.summingDouble(Expense::getAmount)));

            StringBuilder categoryWarnings = new StringBuilder();
            // Example: Specific warnings for high spends
            if (categoryTotals.getOrDefault("Food", 0.0) > 300) {
                categoryWarnings.append(" High food spend—consider meal prepping! ");
            }
            if (categoryTotals.getOrDefault("Entertainment", 0.0) > 200) {
                categoryWarnings.append(" Entertainment is high—movie night alternatives? ");
            }
            if (categoryTotals.getOrDefault("Transport", 0.0) > 150) {
                categoryWarnings.append(" Transport costs rising—try public transit! ");
            }

            if (categoryWarnings.length() > 0) {
                return basePrediction + categoryWarnings.toString();
            }
        }

        return basePrediction;
    }
}
