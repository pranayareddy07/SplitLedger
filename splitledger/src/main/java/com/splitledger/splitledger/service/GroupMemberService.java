package com.splitledger.splitledger.service;

import com.splitledger.splitledger.entity.User;
import org.springframework.stereotype.Service;
import java.util.*;

import com.splitledger.splitledger.dto.MemberResponse;
import com.splitledger.splitledger.entity.GroupMember;
import com.splitledger.splitledger.exception.AlreadyMemberException;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.exception.UserNotFoundException;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;
import com.splitledger.splitledger.repository.GroupMemberRepository;
import com.splitledger.splitledger.repository.UserRepository;

@Service
public class GroupMemberService {
    private final GroupMemberRepository memberRepository;
    private final ExpenseGroupRepository groupRepository;
    private final UserRepository userRepository;

    public GroupMemberService(GroupMemberRepository memberRepository,
            ExpenseGroupRepository groupRepository, UserRepository userRepository) {
        this.memberRepository = memberRepository;
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    public GroupMember addMember(Long groupId, Long userId) {
        if (!groupRepository.existsById(groupId)) {
            throw new GroupNotFoundException("Group not found: " + groupId);
        }
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found: " + userId);
        }
        if (memberRepository.existsByGroupIdAndUserId(groupId, userId)) {
            throw new AlreadyMemberException(userId + " user is already in group " + groupId);
        }
        return memberRepository.save(new GroupMember(groupId, userId));
    }

    public List<MemberResponse> getMembers(Long groupId) {
        if (!groupRepository.existsById(groupId)) {
            throw new GroupNotFoundException("Group not found: " + groupId);
        }
        List<MemberResponse> result = new ArrayList<>();
        for (GroupMember member : memberRepository.findByGroupId(groupId)) {
            User user = userRepository.findById(member.getUserId())
                    .orElseThrow(() -> new UserNotFoundException("User not found: " + member.getUserId()));
            result.add(new MemberResponse(user.getId(), user.getName(), user.getEmail()));
        }
        return result;
    }
}
