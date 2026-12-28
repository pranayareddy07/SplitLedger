package com.splitledger.splitledger.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.splitledger.splitledger.dto.SettlementRequest;
import com.splitledger.splitledger.entity.Settlement;
import com.splitledger.splitledger.service.SettlementService;

@RestController
public class SettlementController {
    private final SettlementService service;

    public SettlementController(SettlementService service) {
        this.service = service;
    }

    @PostMapping("groups/{id}/settlements")
    @ResponseStatus(HttpStatus.CREATED)
    public Settlement settle(@PathVariable Long id, @Valid @RequestBody SettlementRequest request) {
        return service.settle(id, request);
    }

    @GetMapping("/groups/{id}/settlements")
    public List<Settlement> getSettlements(@PathVariable Long id) {
        return service.getSettlements(id);
    }
}
