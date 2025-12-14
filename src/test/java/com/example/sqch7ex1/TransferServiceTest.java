package com.example.sqch7ex1;

import com.example.chapter13.model.Account;
import com.example.chapter13.repository.AccountRepository;
import com.example.chapter13.service.TransferService;
import org.junit.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

class TransferServiceTest {

    private AccountRepository accountRepository = Mockito.mock(AccountRepository.class);
    private TransferService transferService = new TransferService(accountRepository);

    @Test
    public void transferMoney_movesAmount_betweenAccounts() {
        // Arrange
        Account sender = new Account();
        sender.setId(1L);
        sender.setName("Alice");
        sender.setAmount(new BigDecimal("1000"));

        Account receiver = new Account();
        receiver.setId(2L);
        receiver.setName("Bob");
        receiver.setAmount(new BigDecimal("500"));

        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(sender));
        Mockito.when(accountRepository.findById(2L)).thenReturn(Optional.of(receiver));

        // Act
        transferService.transferMoney(1L, 2L, new BigDecimal("100"));

        // Assert
        Mockito.verify(accountRepository)
                .changeAmount(1L, new BigDecimal("900"));
        Mockito.verify(accountRepository)
                .changeAmount(2L, new BigDecimal("600"));
    }
}

