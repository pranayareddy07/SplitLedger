package com.splitledger.splitledger.controller;

import com.splitledger.splitledger.service.SettlementService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SettlementController.class)
class SettlementControllerTest {

    @Autowired MockMvc mockMvc;

    @MockitoBean SettlementService service;

    @Test
    void rejectsNegativeAmount() throws Exception {
        mockMvc.perform(post("/groups/1/settlements")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"fromUserId": 2, "toUserId": 3, "amountPaise": -500}
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(service);
    }
}
