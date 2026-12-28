package com.splitledger.splitledger.service;

import java.util.HashSet;
import java.util.List;

import org.springframework.stereotype.Service;

import com.splitledger.splitledger.dto.CreateExpenseRequest;
import com.splitledger.splitledger.entity.Expense;
import com.splitledger.splitledger.entity.ExpenseShare;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.logic.SplitCalculator;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;
import com.splitledger.splitledger.repository.ExpenseRepository;
import com.splitledger.splitledger.repository.ExpenseShareRepository;
import com.splitledger.splitledger.repository.GroupMemberRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ExpenseService {
    private final ExpenseGroupRepository groupRepository;
    private final GroupMemberRepository memberRepository;
    private final ExpenseRepository expenseRepository;
    private final ExpenseShareRepository shareRepository;
   
    public ExpenseService(ExpenseGroupRepository groupRepository, GroupMemberRepository memberRepository,
            ExpenseRepository expenseRepository, ExpenseShareRepository shareRepository) {
        this.groupRepository = groupRepository;
        this.memberRepository = memberRepository;
        this.expenseRepository = expenseRepository;
        this.shareRepository = shareRepository;
    }

    @Transactional
    public Expense createExpense(Long groupId, CreateExpenseRequest request) {
        validate(groupId, request);
        Expense expense = expenseRepository.save(new Expense(
                groupId, request.getPaidBy(), request.getAmountPaise(), request.getDescription()));
        List<Long> ids = request.getParticipantIds();
        List<Long> amounts = SplitCalculator.equalSplit(request.getAmountPaise(), ids.size());
        for (int i = 0; i < ids.size(); i++) {
            shareRepository.save(new ExpenseShare(expense.getId(), ids.get(i), amounts.get(i)));
        }
        return expense;
    }

    private void validate(Long groupId, CreateExpenseRequest request) {
        if (!groupRepository.existsById(groupId)) {
            throw new GroupNotFoundException("Group " + groupId + " doesnt exist");
        }
        if (request.getAmountPaise() <= 0) {
            throw new IllegalArgumentException("Amount must be above zero");
        }
        List<Long> ids = request.getParticipantIds();
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("Choose at least one participant");
        }
        if (new HashSet<>(ids).size() != ids.size()) {
            throw new IllegalArgumentException("A participant is listed twice");
        }
        if (!memberRepository.existsByGroupIdAndUserId(groupId, request.getPaidBy())) {
            throw new IllegalArgumentException("Payer doesnt exist in this group");
        }
        for (Long userId : ids) {
            if (!memberRepository.existsByGroupIdAndUserId(groupId, userId)) {
                throw new IllegalArgumentException("User " + userId + " is not in this group");
            }
        }
    }

}
