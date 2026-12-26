package com.splitledger.splitledger.dto;

import java.util.List;

public class CreateExpenseRequest {
    private Long paidBy;
    private long amountPaise;
    private String description;
    private List<Long> participantIds;

    public CreateExpenseRequest() {

    }

    public Long getPaidBy() {
        return paidBy;
    }

    public void setPaidBy(Long paidBy) {
        this.paidBy = paidBy;
    }

    public long getAmountPaise() {
        return amountPaise;
    }

    public void setAmountPaise(long amountPaise) {
        this.amountPaise = amountPaise;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Long> getParticipantIds() {
        return participantIds;
    }

    public void setParticipantsId(List<Long> participantIds) {
        this.participantIds = participantIds;
    }
}
