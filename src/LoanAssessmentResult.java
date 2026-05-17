import java.util.List;

public class LoanAssessmentResult {

    private boolean approved;
    private String decisionMessage;
    private double approvedAmount;
    private double monthlyInstallment;
    private double interestAmount;
    private double totalRepayableAmount;
    private String riskLevel;
    private List<String> rejectionReasons;

    public LoanAssessmentResult(boolean approved,
                                String decisionMessage,
                                double approvedAmount,
                                double monthlyInstallment,
                                double interestAmount,
                                double totalRepayableAmount,
                                String riskLevel,
                                List<String> rejectionReasons) {

        this.approved = approved;
        this.decisionMessage = decisionMessage;
        this.approvedAmount = approvedAmount;
        this.monthlyInstallment = monthlyInstallment;
        this.interestAmount = interestAmount;
        this.totalRepayableAmount = totalRepayableAmount;
        this.riskLevel = riskLevel;
        this.rejectionReasons = rejectionReasons;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getDecisionMessage() {
        return decisionMessage;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public double getMonthlyInstallment() {
        return monthlyInstallment;
    }

    public double getInterestAmount() {
        return interestAmount;
    }

    public double getTotalRepayableAmount() {
        return totalRepayableAmount;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public List<String> getRejectionReasons() {
        return rejectionReasons;
    }

    public void printResult() {

        System.out.println("==================================");
        System.out.println("LOAN ASSESSMENT RESULT");
        System.out.println("==================================");

        System.out.println("Approved: " + approved);
        System.out.println("Message: " + decisionMessage);
        System.out.println("Risk Level: " + riskLevel);
        System.out.println("Approved Amount: " + approvedAmount);
        System.out.println("Interest Amount: " + interestAmount);
        System.out.println("Total Repayable Amount: " + totalRepayableAmount);
        System.out.println("Monthly Installment: " + monthlyInstallment);

        if (rejectionReasons != null && !rejectionReasons.isEmpty()) {

            System.out.println("\nRejection Reasons:");

            for (String reason : rejectionReasons) {
                System.out.println("- " + reason);
            }
        }

        System.out.println("==================================");
    }
}
