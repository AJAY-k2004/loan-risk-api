package com.msmelabs.loan_risk_api.controller;

import com.msmelabs.loan_risk_api.dto.FinancialRequest;
import com.msmelabs.loan_risk_api.dto.FinancialResponse;
import com.msmelabs.loan_risk_api.service.RiskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // allow React frontend
public class LoanRiskController {

    private final RiskService riskService;

    @PostMapping("/analyze")
    public ResponseEntity<FinancialResponse> analyze(@RequestBody FinancialRequest request) {
        FinancialResponse response = riskService.analyzeRisk(request);
        return ResponseEntity.ok(response);
    }
}
