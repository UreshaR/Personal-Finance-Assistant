package com.uresha.finance_service.controller;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

import com.uresha.finance_service.model.Transaction;
import com.uresha.finance_service.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

    @Mock
    private TransactionRepository repository;

    @Mock
    private KafkaTemplate<String, Transaction> kafka;

    @InjectMocks
    private TransactionController controller;

    @Test
    void addSavesTransactionAndPublishesIt() {
        Transaction input = new Transaction();
        input.setCategory("Food");
        when(repository.save(input)).thenReturn(input);

        Transaction result = controller.add(input);

        assertSame(input, result);
        verify(repository).save(input);
        verify(kafka).send("transactions", "Food", input);
    }
}