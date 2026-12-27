package com.splitledger.splitledger.logic;

import java.util.ArrayList;
import java.util.List;

public class SplitCalculator {
    public static List<Long> equalSplit(long totalPaise, int people) {
        if (totalPaise <= 0) {
            throw new IllegalArgumentException("totalPaise must be greater than 0");
        }
        if (people <= 0) {
            throw new IllegalArgumentException("people must be at least 1");
        }
        List<Long> shares = new ArrayList<>();
        long base = totalPaise / people;
        long leftOver = totalPaise % people;
        for (int i = 0; i < people; i++) {
            if (i < leftOver) {
                shares.add(base + 1);
            } else {
                shares.add(base);
            }
        }
        return shares;
    }

}