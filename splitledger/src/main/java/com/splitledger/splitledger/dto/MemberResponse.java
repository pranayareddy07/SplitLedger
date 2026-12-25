package com.splitledger.splitledger.dto;

public class MemberResponse {
    private Long userId;
    private String name;
    private String email;

    public MemberResponse(Long userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
