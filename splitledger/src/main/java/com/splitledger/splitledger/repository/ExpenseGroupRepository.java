package com.splitledger.splitledger.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitledger.splitledger.entity.ExpenseGroup;

public interface ExpenseGroupRepository extends JpaRepository<ExpenseGroup, Long> {

    
}