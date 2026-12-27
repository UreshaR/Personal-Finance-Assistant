package com.uresha.finance_service.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.uresha.finance_service.model.Transaction;
import com.uresha.finance_service.repository.TransactionRepository;
import org.springframework.kafka.core.KafkaTemplate;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    
    private final TransactionRepository repository;
    private final KafkaTemplate<String, Transaction> kafka;

    public TransactionController(TransactionRepository repository,
                                KafkaTemplate<String, Transaction> kafka) {
        this.repository = repository;
        this.kafka = kafka;
}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction add(@Valid @RequestBody Transaction transaction) {
       Transaction saved = repository.save(transaction);
        kafka.send("transactions", saved.getCategory(), saved);
        return saved;
    }

    @GetMapping
    public List<Transaction> list() {
        return repository.findAll();
    }
}
