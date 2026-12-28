package com.splitledger.splitledger.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.splitledger.splitledger.entity.Expense;
import com.splitledger.splitledger.entity.ExpenseShare;

public class BalanceCalculatorTest {
    @Test
    void calculatesBalancesForTwoExpenses() {
        List<Expense> expenses = List.of(
                new Expense(1L, 1L, 90000, "Dinner"), // you paid
                new Expense(1L, 2L, 30000, "Cab") // A paid
        );

        List<ExpenseShare> shares = List.of(
                new ExpenseShare(1L, 1L, 30000),
                new ExpenseShare(1L, 2L, 30000),
                new ExpenseShare(1L, 3L, 30000),
                new ExpenseShare(2L, 1L, 10000),
                new ExpenseShare(2L, 2L, 10000),
                new ExpenseShare(2L, 3L, 10000));

        Map<Long, Long> result = BalanceCalculator.calculate(expenses, shares,List.of());

        assertEquals(Map.of(1L, 50000L, 2L, -10000L, 3L, -40000L), result);
    }
}
