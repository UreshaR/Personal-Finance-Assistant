package com.uresha.insights_service.controller;

import com.uresha.insights_service.service.InsightsService;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InsightsController {

    private final InsightsService service;

    public InsightsController(InsightsService service) {
        this.service = service;
    }

    @GetMapping("/insights")
    public Map<String, BigDecimal> insights() {
        return service.totals();
    }
}
