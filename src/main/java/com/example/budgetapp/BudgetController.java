// package com.example.budgetapp;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PostMapping;
// import java.time.LocalDate;
// import java.util.List;

// @Controller  // Handles web requests (Thymeleaf views)
// public class BudgetController {

//     @Autowired
//     private BudgetService budgetService;

//     // Home page: Show form, expenses list, and prediction
//     @GetMapping("/")
//     public String home(Model model) {
//         List<Expense> expenses = budgetService.getAllExpenses();
//         String prediction = budgetService.getPrediction(LocalDate.now());
//         model.addAttribute("expenses", expenses);
//         model.addAttribute("prediction", prediction);
//         model.addAttribute("expense", new Expense());  // Empty form for adding
//         return "index";  // Refers to index.html template
//     }

//     // Handle form submission: Add expense and redirect to home
//     @PostMapping("/add-expense")
//     public String addExpense(@ModelAttribute Expense expense, Model model) {
//         budgetService.addExpense(expense);
//         return "redirect:/";  // Refresh home page to show updated list/prediction
//     }
// }   