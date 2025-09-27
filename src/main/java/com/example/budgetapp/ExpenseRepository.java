package com.example.budgetapp;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // Marks as Spring component
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // Custom query: Find expenses in a date range (for monthly total)
    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);
}