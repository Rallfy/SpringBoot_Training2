package com.example.sqch7ex1.controller;


import com.example.chapter10.controller.PaymentBodyController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentBodyController.class)
class PaymentBodyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void makePayment_returnsAcceptedAndEchoesBody() throws Exception {
        String json = """
                {
                  "amount": 123.45
                }
                """;

        mockMvc.perform(post("/payment-body").contentType(MediaType.APPLICATION_JSON).content(json)).andExpect(status().isAccepted()).andExpect(content().contentType("application/json")).andExpect(jsonPath("$.amount").value(123.45));
    }
}

