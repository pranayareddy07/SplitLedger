package com.splitledger.splitledger.service;

import com.splitledger.splitledger.dto.SettlementRequest;
import com.splitledger.splitledger.exception.GroupNotFoundException;
import com.splitledger.splitledger.exception.InvalidSettlementException;
import com.splitledger.splitledger.repository.ExpenseGroupRepository;
import com.splitledger.splitledger.repository.GroupMemberRepository;
import com.splitledger.splitledger.repository.SettlementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SettlementServiceTest {

    @Mock
    SettlementRepository settlementRepository;
    @Mock
    ExpenseGroupRepository groupRepository;
    @Mock
    GroupMemberRepository memberRepository;

    @InjectMocks
    SettlementService service;

    @Test
    void rejectsPayingYourself() {
        // arrange: pretend group 1 exists
        when(groupRepository.existsById(1L)).thenReturn(true);
        SettlementRequest request = new SettlementRequest(2L, 2L, 10000);

        // act and check: it should refuse
        assertThrows(InvalidSettlementException.class,
                () -> service.settle(1L, request));

        // nothing should be saved
        verify(settlementRepository, never()).save(any());
    }

    @Test
    void rejectsUnknownGroup() {
        when(groupRepository.existsById(99L)).thenReturn(false);
        SettlementRequest request = new SettlementRequest(2L, 3L, 10000);

        assertThrows(GroupNotFoundException.class,
                () -> service.settle(99L, request));

        verify(settlementRepository, never()).save(any());
    }
}