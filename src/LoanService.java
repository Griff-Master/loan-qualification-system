import java.util.ArrayList;
import java.util.List;

public class LoanService {

    private LoanCalculator loanCalculator = new LoanCalculator();

    public LoanAssessmentResult assessLoan(Member member,
                                           LoanRequest loanRequest) {

        List<String> rejectionReasons = new ArrayList<>();

        if (!member.isEmployed()) {
            rejectionReasons.add("Member is not employed");
        }

        if (!member.isEligibleByMembershipDuration()) {
            rejectionReasons.add(
                    "Member has not met minimum membership duration"
            );
        }

        if (!member.isCreditScoreAcceptable()) {
            rejectionReasons.add(
                    "Credit score is below required minimum"
            );
        }

        if (!loanRequest.isValidAmount()) {
            rejectionReasons.add(
                    "Requested amount is invalid"
            );
        }

        if (!loanRequest.isValidRepaymentPeriod()) {
            rejectionReasons.add(
                    "Repayment period is invalid"
            );
        }

        double maximumLoanAmount =
                loanCalculator.calculateMaximumLoanAmount(member);

        if (loanRequest.getRequestedAmount() > maximumLoanAmount) {
            rejectionReasons.add(
                    "Requested amount exceeds maximum allowed loan amount"
            );
        }

        if (member.getExistingLoanBalance() >
                (member.getMonthlySalary() * 0.50)) {

            rejectionReasons.add(
                    "Existing loan balance is too high"
            );
        }

        String riskLevel = determineRiskLevel(member);

        if (!rejectionReasons.isEmpty()) {

            return new LoanAssessmentResult(
                    false,
                    "Loan rejected",
                    0,
                    0,
                    0,
                    0,
                    riskLevel,
                    rejectionReasons
            );
        }

        LoanBreakdown breakdown =
                loanCalculator.calculateBreakdown(
                        loanRequest.getRequestedAmount(),
                        loanRequest.getRepaymentMonths()
                );

        return new LoanAssessmentResult(
                true,
                "Loan approved successfully",
                breakdown.getPrincipalAmount(),
                breakdown.getMonthlyInstallment(),
                breakdown.getInterestAmount(),
                breakdown.getTotalRepayableAmount(),
                riskLevel,
                rejectionReasons
        );
    }

    private String determineRiskLevel(Member member) {

        int score = member.getCreditScore();

        if (score >= 750) {
            return "LOW RISK";
        } else if (score >= 650) {
            return "MEDIUM RISK";
        } else if (score >= 600) {
            return "HIGH RISK";
        } else {
            return "REJECTED";
        }
    }
}
