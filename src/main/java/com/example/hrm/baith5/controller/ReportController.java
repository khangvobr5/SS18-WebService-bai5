package com.example.hrm.baith5.controller;

import com.example.hrm.baith5.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/revenue")
    public ResponseEntity<BigDecimal> getRevenue(@RequestParam String type) {
        return ResponseEntity.ok(reportService.getRevenueReport(type));
    }
}