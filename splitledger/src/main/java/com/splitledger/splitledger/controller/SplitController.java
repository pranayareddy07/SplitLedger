package com.splitledger.splitledger.controller;

import com.splitledger.splitledger.logic.SplitCalculator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController 
public class SplitController {
    @GetMapping("/split")
    public List<Long> split(
        @RequestParam long total,
        @RequestParam int people
    ){
        return SplitCalculator.equalSplit(total, people);
    }
}
