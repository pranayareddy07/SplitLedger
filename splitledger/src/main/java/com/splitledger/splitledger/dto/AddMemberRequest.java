package com.splitledger.splitledger.dto;

public class AddMemberRequest {
    private Long userId;

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
}
