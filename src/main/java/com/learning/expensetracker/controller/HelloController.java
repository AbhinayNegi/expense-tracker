package com.learning.expensetracker.controller;

import com.learning.expensetracker.dto.CreateExpenseRequest;
import com.learning.expensetracker.model.Expense;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String sayHello() {
        return "Hello World";
    }

    @GetMapping("/api/info")
    public String getApplicationInfo() {
        return "Expense Tracker API v1.0";
    }

    @GetMapping("/api/expenses/1")
    public Expense getExpense() {

        return new Expense(
          1,
          "Books",
          500.0
        );
    }

    @GetMapping("/api/expenses/2")
    public Expense getIInternetBill() {

        return new Expense(
                2,
                "Internet Bill",
                999.0
        );
    }

    @GetMapping("/api/expenses")
    public List<Expense> getAllExpenses() {
        Expense groceries = new Expense(
                1, "Groceries", 500.0
        );

        Expense internet = new Expense(
                2, "Internet Bill", 999.0
        );

        return List.of(groceries, internet);
    }

    @GetMapping("/api/expenses/recent")
    public List<Expense> getRecentExpenses() {
                return List.of(
                        new Expense(3, "Electricity Bill", 1500),
                        new Expense(4, "Mobile Recharge", 299),
                        new Expense(5, "Petrol", 2000)
                );
    }

    @PostMapping("/api/expenses")
    @ResponseStatus(HttpStatus.CREATED)
    public Expense createExpense(@Valid @RequestBody CreateExpenseRequest request){
        return new Expense(
                100,
                request.description(),
                request.amount()
        );
    }
}
