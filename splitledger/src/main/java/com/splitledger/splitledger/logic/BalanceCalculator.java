package com.splitledger.splitledger.logic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.splitledger.splitledger.entity.Expense;
import com.splitledger.splitledger.entity.ExpenseShare;
import com.splitledger.splitledger.entity.Settlement;

public class BalanceCalculator {
    public static Map<Long, Long> calculate(List<Expense> expenses, List<ExpenseShare> shares,
            List<Settlement> settlements) {
        Map<Long, Long> balances = new HashMap<>();
        for (Expense e : expenses) {
            balances.merge(e.getPaidBy(), e.getAmountPaise(), Long::sum);
        }
        for (ExpenseShare s : shares) {
            balances.merge(s.getUserId(), -s.getAmountPaise(), Long::sum);
        }
        for (Settlement s : settlements) {
            balances.merge(s.getFromUserId(), s.getAmountPaise(), Long::sum);
            balances.merge(s.getToUserId(), -s.getAmountPaise(), Long::sum);
        }
        return balances;
    }
}
