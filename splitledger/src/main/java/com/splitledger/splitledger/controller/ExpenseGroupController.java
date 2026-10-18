package com.splitledger.splitledger.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.splitledger.splitledger.dto.CreateGroupRequest;
import com.splitledger.splitledger.entity.ExpenseGroup;
import com.splitledger.splitledger.service.ExpenseGroupService;

@RestController
public class ExpenseGroupController {
    private final ExpenseGroupService service;

    public ExpenseGroupController(ExpenseGroupService service) {
        this.service = service;
    }

    @PostMapping("/groups")
    public ExpenseGroup createGroup(@RequestBody CreateGroupRequest groupDetails) {
        ExpenseGroup group = new ExpenseGroup();
        group.setName(groupDetails.getName());

        return service.createGroup(group);
    }

    @GetMapping("/groups/{id}")
    public ExpenseGroup getGroupById(@PathVariable Long id) {
        return service.getGroupById(id);
    }
}
