package com.splitledger.splitledger.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.splitledger.splitledger.dto.SettlementRequest;
import com.splitledger.splitledger.entity.Settlement;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;
import com.splitledger.splitledger.repository.GroupMemberRepository;
import com.splitledger.splitledger.repository.SettlementRepository;
import com.splitledger.splitledger.exception.InvalidSettlementException;

@Service
public class SettlementService {
    private final SettlementRepository settlementRepository;
    private final ExpenseGroupRepository groupRepository;
    private final GroupMemberRepository memberRepository;

    public SettlementService(SettlementRepository settlementRepository, ExpenseGroupRepository groupRepository,
            GroupMemberRepository memberRepository) {
        this.settlementRepository = settlementRepository;
        this.groupRepository = groupRepository;
        this.memberRepository = memberRepository;
    }

    public Settlement settle(Long groupId, SettlementRequest request) {
        if (!groupRepository.existsById(groupId)) {
            throw new GroupNotFoundException("Group not found: " + groupId);
        }
        if (request.fromUserId().equals(request.toUserId())) {
            throw new InvalidSettlementException("You can't pay yourself");
        }
        if (!memberRepository.existsByGroupIdAndUserId(groupId, request.fromUserId())) {
            throw new InvalidSettlementException("Payer is not a member of this group");
        }
        if (!memberRepository.existsByGroupIdAndUserId(groupId, request.toUserId())) {
            throw new InvalidSettlementException("Receiver is not a member of this group");
        }
        return settlementRepository.save(new Settlement(groupId,
                request.fromUserId(), request.toUserId(), request.amountPaise()));
    }

    public List<Settlement> getSettlements(Long groupId) {
        if (!groupRepository.existsById(groupId)) {
            throw new GroupNotFoundException("Group not found: " + groupId);
        }
        return settlementRepository.findByGroupId(groupId);
    }
}
