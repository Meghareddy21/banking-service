package com.bank.repository;



import org.springframework.data.mongodb.repository.MongoRepository;

import com.bank.model.Transaction;

import java.util.List;

public interface TransactionRepository extends MongoRepository<Transaction, String> {
    List<Transaction> findBySourceAccount(String acc);
}

