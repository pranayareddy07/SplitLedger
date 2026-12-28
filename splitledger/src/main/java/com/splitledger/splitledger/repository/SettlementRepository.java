package com.splitledger.splitledger.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.splitledger.splitledger.entity.Settlement;

@Repository
public interface SettlementRepository extends JpaRepository<Settlement,Long> {
    List<Settlement> findByGroupId(Long groupId);
}
