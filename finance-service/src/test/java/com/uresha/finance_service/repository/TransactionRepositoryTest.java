package com.uresha.finance_service.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.uresha.finance_service.model.Transaction;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@Testcontainers
@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
class TransactionRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17");

    @Autowired
    private TransactionRepository repository;

    @Test
    void savesAndReadsTransaction() {
        Transaction input = new Transaction();
        input.setDescription("Lunch");
        input.setAmount(new BigDecimal("450.00"));
        input.setCategory("Food");
        input.setTransactionDate(LocalDate.of(2026, 12, 27));

        Transaction saved = repository.saveAndFlush(input);
        Transaction found = repository.findById(saved.getId()).orElseThrow();

        assertThat(found.getCategory()).isEqualTo("Food");
        assertThat(found.getAmount()).isEqualByComparingTo("450.00");
    }
}