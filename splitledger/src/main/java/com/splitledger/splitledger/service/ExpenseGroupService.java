package com.splitledger.splitledger.service;

import org.springframework.stereotype.Service;

import com.splitledger.splitledger.entity.ExpenseGroup;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;

@Service
public class ExpenseGroupService {
    private final ExpenseGroupRepository repository;

    public ExpenseGroupService(ExpenseGroupRepository repository) {
        this.repository = repository;
    }

    public ExpenseGroup createGroup(ExpenseGroup group) {
        return repository.save(group);
    }

    public ExpenseGroup getGroupById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new GroupNotFoundException("Group not found: "+id));
    }
}
