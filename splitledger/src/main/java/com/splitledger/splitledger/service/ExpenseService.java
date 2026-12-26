package com.splitledger.splitledger.service;

import java.util.HashSet;
import java.util.List;

import org.springframework.stereotype.Service;

import com.splitledger.splitledger.dto.CreateExpenseRequest;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;
import com.splitledger.splitledger.repository.GroupMemberRepository;

@Service
public class ExpenseService {
    private final ExpenseGroupRepository groupRepository;
    private final GroupMemberRepository memberRepository;

    public ExpenseService(ExpenseGroupRepository groupRepository, GroupMemberRepository memberRepository) {
        this.groupRepository = groupRepository;
        this.memberRepository = memberRepository;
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
