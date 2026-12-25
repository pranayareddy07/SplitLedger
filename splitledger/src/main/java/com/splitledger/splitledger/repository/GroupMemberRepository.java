package com.splitledger.splitledger.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitledger.splitledger.entity.GroupMember;

public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {
    boolean existsByGroupIdAndUserId(Long groupId, Long userId);
    public List<GroupMember> findByGroupId(Long groupId);

}
