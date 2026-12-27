package com.splitledger.splitledger.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.splitledger.splitledger.entity.Expense;
import com.splitledger.splitledger.entity.ExpenseShare;
import com.splitledger.splitledger.logic.BalanceCalculator;
import com.splitledger.splitledger.repository.ExpenseRepository;
import com.splitledger.splitledger.repository.ExpenseShareRepository;

@Service
public class BalanceService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseShareRepository shareRepository;

    public BalanceService(ExpenseRepository expenseRepository,
                          ExpenseShareRepository shareRepository) {
        this.expenseRepository = expenseRepository;
        this.shareRepository = shareRepository;
    }

    public Map<Long, Long> getBalances(Long groupId) {
        List<Expense> expenses = expenseRepository.findByGroupId(groupId);
        List<Long> ids = expenses.stream().map(Expense::getId).toList();
        List<ExpenseShare> shares = shareRepository.findByExpenseIdIn(ids);
        return BalanceCalculator.calculate(expenses, shares);
    }
}
