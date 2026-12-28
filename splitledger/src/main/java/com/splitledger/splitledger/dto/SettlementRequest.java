package com.splitledger.splitledger.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SettlementRequest(
        @NotNull Long fromUserId,
        @NotNull Long toUserId,
        @Positive long amountPaise) {
}