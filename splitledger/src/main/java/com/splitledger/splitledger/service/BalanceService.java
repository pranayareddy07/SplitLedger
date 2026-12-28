package com.splitledger.splitledger.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.splitledger.splitledger.entity.Expense;
import com.splitledger.splitledger.entity.ExpenseShare;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.logic.BalanceCalculator;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;
import com.splitledger.splitledger.repository.ExpenseRepository;
import com.splitledger.splitledger.repository.ExpenseShareRepository;

@Service
public class BalanceService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseShareRepository shareRepository;
    private final ExpenseGroupRepository groupRepository;

    public BalanceService(ExpenseRepository expenseRepository,
            ExpenseShareRepository shareRepository, ExpenseGroupRepository groupRepository) {
        this.expenseRepository = expenseRepository;
        this.shareRepository = shareRepository;
        this.groupRepository = groupRepository;
    }

    public Map<Long, Long> getBalances(Long groupId) {
        if (!groupRepository.existsById(groupId)) {
            throw new GroupNotFoundException("Group not found: " + groupId);
        }
        List<Expense> expenses = expenseRepository.findByGroupId(groupId);
        if (expenses.isEmpty()) {
            return Map.of();
        }
        List<Long> ids = expenses.stream().map(Expense::getId).toList();
        List<ExpenseShare> shares = shareRepository.findByExpenseIdIn(ids);
        return BalanceCalculator.calculate(expenses, shares);
    }
}
