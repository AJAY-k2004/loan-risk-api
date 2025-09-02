package com.msmelabs.loan_risk_api.repo;

import com.msmelabs.loan_risk_api.model.FinancialData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinancialDataRepository extends JpaRepository<FinancialData, Long> {
}
