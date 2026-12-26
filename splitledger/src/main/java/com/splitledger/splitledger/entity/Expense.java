package com.splitledger.splitledger.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "expenses")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long groupId;

    @Column(nullable = false)
    private Long paidBy;
    private long amountPaise;
    private String description;

    public Expense() {

    }

    public Expense(Long groupId, Long paidBy, long amountPaise, String description) {
        this.groupId = groupId;
        this.paidBy = paidBy;
        this.amountPaise = amountPaise;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public Long getGroupId() {
        return groupId;
    }

    public Long getPaidBy() {
        return paidBy;
    }

    public long getAmountPaise() {
        return amountPaise;
    }

    public String getDescription() {
        return description;
    }

}
