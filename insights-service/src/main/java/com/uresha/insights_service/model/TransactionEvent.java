package com.uresha.insights_service.model;

import java.math.BigDecimal;

public record TransactionEvent(String category, BigDecimal amount) {
}