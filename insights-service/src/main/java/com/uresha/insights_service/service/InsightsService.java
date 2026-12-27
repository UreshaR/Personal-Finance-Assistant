package com.uresha.insights_service.service;

import com.uresha.insights_service.model.TransactionEvent;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

@Service
public class InsightsService {

    private final Map<String, BigDecimal> totals = new ConcurrentHashMap<>();
    private final JsonMapper mapper;

    public InsightsService(JsonMapper mapper) {
        this.mapper = mapper;
    }

    @KafkaListener(topics = "transactions")
    public void onTransaction(String message) {
        TransactionEvent event = mapper.readValue(message, TransactionEvent.class);
        totals.merge(event.category(), event.amount(), BigDecimal::add);
    }

    public Map<String, BigDecimal> totals() {
        return totals;
    }
}