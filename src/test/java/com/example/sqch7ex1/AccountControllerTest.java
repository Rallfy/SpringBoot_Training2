package com.example.sqch7ex1;

import com.example.chapter13.controller.AccountController;
import com.example.chapter13.service.TransferService;
import org.junit.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransferService transferService; // injected as mock

    @Test
    void transferEndpoint_callsService_withCorrectData() throws Exception {
        String json = """
            {
              "senderAccountId": 1,
              "receiverAccountId": 2,
              "amount": 100
            }
            """;

        mockMvc.perform(post("/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        Mockito.verify(transferService).transferMoney(
                1L, 2L, new BigDecimal("100")
        );
    }
}