package com.splitledger.splitledger.logic;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SplitCalculatorTest {

    @Test
    void splits100RupeesAmongThree() {
        assertEquals(List.of(3334L,3333L,3333L), SplitCalculator.equalSplit(10000, 3));
    }
    @Test 
    void exactDivisionGivesEqualShares(){
        assertEquals(List.of(333L,333L,333L), SplitCalculator.equalSplit(999, 3));
    }
    @Test 
    void leftoverPaisaGoesToFirstPeople(){
        assertEquals(List.of(234L,233L,233L), SplitCalculator.equalSplit(700, 3));
    }
    @Test 
    void splitAmongFive(){
        assertEquals(List.of(2001L,2001L,2000L,2000L,2000L), SplitCalculator.equalSplit(10002, 5));
    }
    @Test 
    void rejectsZeroPeople(){
        assertThrows(IllegalArgumentException.class,()-> SplitCalculator.equalSplit(1000,0));
    }
    @Test 
    void rejectsNegativeMoney(){
        assertThrows(IllegalArgumentException.class,()->SplitCalculator.equalSplit(-1000, 4));
    }
    @Test
    void rejectsNegativePeople(){
        assertThrows(IllegalArgumentException.class, ()->SplitCalculator.equalSplit(1000, -3));
    }
    @Test
    void rejectsZeroMoney(){
        assertThrows(IllegalArgumentException.class, ()->SplitCalculator.equalSplit(0, 4));
    }

}
