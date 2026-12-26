package com.splitledger.splitledger.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.splitledger.splitledger.dto.CreateExpenseRequest;
import com.splitledger.splitledger.entity.Expense;
import com.splitledger.splitledger.service.ExpenseService;

@RestController
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping("/groups/{groupId}/expenses")
    public Expense createExpense(@PathVariable Long groupId, @RequestBody CreateExpenseRequest request) {
        return service.createExpense(groupId, request);
    }
}
