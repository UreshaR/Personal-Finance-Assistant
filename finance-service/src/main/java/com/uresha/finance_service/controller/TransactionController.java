package com.uresha.finance_service.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.uresha.finance_service.model.Transaction;
import com.uresha.finance_service.repository.TransactionRepository;


@RestController
@RequestMapping("/transactions")
public class TransactionController {
    
    private final TransactionRepository repository;

    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction add(@Valid @RequestBody Transaction transaction) {
        return repository.save(transaction);
    }

    @GetMapping
    public List<Transaction> list() {
        return repository.findAll();
    }
}
