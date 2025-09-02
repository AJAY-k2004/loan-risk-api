package com.msmelabs.loan_risk_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FinancialResponse {
    private String riskLevel;
    private String recommendation;
}
