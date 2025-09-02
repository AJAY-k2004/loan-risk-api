package com.msmelabs.loan_risk_api.dto;

import lombok.Data;

@Data
public class FinancialRequest {
    private String businessName;
    private Double monthlyIncome;
    private Double monthlyExpenses;
    private Double loanAmount;
    private Integer tenureMonths;
}
