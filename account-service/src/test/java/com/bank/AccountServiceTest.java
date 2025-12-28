package com.bank;

import com.bank.model.Account;
import com.bank.repo.AccountRepository;
import com.bank.service.AccountService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountServiceTest {

    private final AccountRepository repo = mock(AccountRepository.class);
    private final AccountService service = new AccountService(repo);

    @Test
    void testCreateAccount() {
        Account acc = new Account("A100", "Alice", 500.0, true);

        when(repo.save(acc)).thenReturn(acc);

        Account created = service.createAccount(acc);

        assertEquals("A100", created.getAccountNumber());
        verify(repo, times(1)).save(acc);
    }

    @Test
    void testGetAccount() {
        Account acc = new Account("A100", "Alice", 500.0, true);

        when(repo.findByAccountNumber("A100")).thenReturn(acc);

        Account fetched = service.getAccount("A100");

        assertEquals("Alice", fetched.getHolderName());
    }

    @Test
    void testUpdateBalance() {
        Account acc = new Account("A100", "Alice", 500.0, true);
        when(repo.findByAccountNumber("A100")).thenReturn(acc);
        when(repo.save(acc)).thenReturn(acc);

        Account updated = service.updateBalance("A100", 200.0);
        assertEquals(700.0, updated.getBalance());
    }
}
