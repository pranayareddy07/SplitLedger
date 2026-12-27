package com.splitledger.splitledger.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.splitledger.splitledger.service.BalanceService;

@RestController
public class BalanceController {
    private final BalanceService balanceService;

    public BalanceController(BalanceService balanceService) {
        this.balanceService = balanceService;
    }

    @GetMapping("/groups/{id}/balances")
    public Map<Long, Long> getBalances(@PathVariable Long id) {
        return balanceService.getBalances(id);
    }
}
