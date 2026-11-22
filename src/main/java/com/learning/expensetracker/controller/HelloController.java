package com.learning.expensetracker.controller;

import com.learning.expensetracker.model.Expense;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
