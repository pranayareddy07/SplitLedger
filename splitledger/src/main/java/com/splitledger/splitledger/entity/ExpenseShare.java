package com.splitledger.splitledger.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "expense_shares")
public class ExpenseShare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long expenseId;

    @Column(nullable = false)
    private Long userId;
    private long amountPaise;

    public ExpenseShare() {

    }

    public ExpenseShare( Long expenseId, Long userId, long amountPaise) {
        this.expenseId = expenseId;
        this.userId = userId;
        this.amountPaise = amountPaise;
    }

    public Long getId() {
        return id;
    }

    public Long getExpenseId() {
        return expenseId;
    }

    public Long getUserId() {
        return userId;
    }

    public long getAmountPaise() {
        return amountPaise;
    }
}
