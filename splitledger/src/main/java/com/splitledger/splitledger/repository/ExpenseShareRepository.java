package com.splitledger.splitledger.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitledger.splitledger.entity.ExpenseShare;

public interface ExpenseShareRepository extends JpaRepository<ExpenseShare,Long> {
    List<ExpenseShare> findByExpenseId(Long expenseId);
    List<ExpenseShare> findByExpenseIdIn(List<Long> expenseIds);
}
