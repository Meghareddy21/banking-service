package com.bank.service;

import com.bank.client.AccountClient;
import com.bank.client.NotificationClient;
import com.bank.model.Transaction;
import com.bank.repository.TransactionRepository;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class TransactionServiceTest {

    @Mock
    private TransactionRepository repo;

    @Mock
    private AccountClient accountClient;

    @Mock
    private NotificationClient notificationClient;

    @InjectMocks
    private TransactionService service;

    public TransactionServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDeposit() {
        Transaction response = service.deposit("A100", 200.0);

        assertEquals("DEPOSIT", response.getType());
        assertEquals(200.0, response.getAmount());

        verify(accountClient, times(1))
                .updateBalance(eq("A100"), eq(Map.of("amount", 200.0)));

        verify(notificationClient, times(1))
                .send(anyMap());

        verify(repo, times(1)).save(any(Transaction.class));
    }

    @Test
    void testWithdraw() {
        Transaction response = service.withdraw("A100", 50.0);

        assertEquals("WITHDRAW", response.getType());
        assertEquals(50.0, response.getAmount());

        verify(accountClient, times(1))
                .updateBalance(eq("A100"), eq(Map.of("amount", -50.0)));

        verify(notificationClient, times(1))
                .send(anyMap());

        verify(repo, times(1)).save(any(Transaction.class));
    }

    @Test
    void testTransfer() {
        Transaction response = service.transfer("A100", "A200", 50.0);

        assertEquals("TRANSFER", response.getType());
        assertEquals(50.0, response.getAmount());

        verify(accountClient, times(1))
                .updateBalance(eq("A100"), eq(Map.of("amount", -50.0)));

        verify(accountClient, times(1))
                .updateBalance(eq("A200"), eq(Map.of("amount", 50.0)));

        verify(notificationClient, times(1))
                .send(anyMap());

        verify(repo, times(1)).save(any(Transaction.class));
    }
}
