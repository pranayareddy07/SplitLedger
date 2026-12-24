package com.splitledger.splitledger.controller;
import com.splitledger.splitledger.dto.AddMemberRequest;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.splitledger.splitledger.entity.GroupMember;
import com.splitledger.splitledger.service.GroupMemberService;

@RestController
public class GroupMemberController {
    private final GroupMemberService service;

    public GroupMemberController(GroupMemberService service){
        this.service=service;
    }

    @PostMapping("/groups/{groupId}/members")
    public GroupMember addMember(@PathVariable Long groupId,@RequestBody AddMemberRequest request){
        return service.addMember(groupId, request.getUserId());
    }
}
