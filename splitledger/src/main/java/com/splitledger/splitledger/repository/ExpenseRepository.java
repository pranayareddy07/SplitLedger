package com.splitledger.splitledger.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitledger.splitledger.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense,Long>{
    List<Expense> findByGroupId(Long groupId);
}
