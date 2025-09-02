package com.msmelabs.loan_risk_api.service;

import com.msmelabs.loan_risk_api.dto.FinancialRequest;
import com.msmelabs.loan_risk_api.dto.FinancialResponse;
import com.msmelabs.loan_risk_api.model.FinancialData;
import com.msmelabs.loan_risk_api.repo.FinancialDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiskService {

    private final FinancialDataRepository repository;

    public FinancialResponse analyzeRisk(FinancialRequest request) {

        // Save to DB
        FinancialData data = new FinancialData(
                null,
                request.getBusinessName(),
                request.getMonthlyIncome(),
                request.getMonthlyExpenses(),
                request.getLoanAmount(),
                request.getTenureMonths()
        );
        repository.save(data);

        // Simple risk calculation
        double savings = request.getMonthlyIncome() - request.getMonthlyExpenses();
        double emi = request.getLoanAmount() / request.getTenureMonths();
        String risk;
        String recommendation;

        if (savings <= 0) {
            risk = "High Risk";
            recommendation = "Cut expenses or increase income.";
        } else {
            double ratio = emi / savings;
            if (ratio > 1) {
                risk = "Very High Risk";
                recommendation = "Reduce loan or extend tenure.";
            } else if (ratio > 0.5) {
                risk = "Moderate Risk";
                recommendation = "Consider revising budget.";
            } else {
                risk = "Low Risk";
                recommendation = "Loan seems manageable.";
            }
        }

        return new FinancialResponse(risk, recommendation);
    }
}
