document.getElementById("riskForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    const data = {
        businessName: document.getElementById("businessName").value,
        monthlyIncome: parseFloat(document.getElementById("monthlyIncome").value),
        monthlyExpenses: parseFloat(document.getElementById("monthlyExpenses").value),
        loanAmount: parseFloat(document.getElementById("loanAmount").value),
        tenureMonths: parseInt(document.getElementById("tenureMonths").value)
    };

    try {
        const response = await fetch("/api/risk/analyze", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(data)
        });

        if (!response.ok) throw new Error("Network response was not ok");

        const result = await response.json();

        document.getElementById("riskLevel").textContent = "Risk Level: " + result.riskLevel;
        document.getElementById("recommendation").textContent = "Recommendation: " + result.recommendation;

    } catch (error) {
        alert("Error: " + error.message);
    }
});
