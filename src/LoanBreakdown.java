public class LoanBreakdown {

    private double principalAmount;
    private double interestAmount;
    private double totalRepayableAmount;
    private double monthlyInstallment;

    public LoanBreakdown(double principalAmount,
                         double interestAmount,
                         double totalRepayableAmount,
                         double monthlyInstallment) {

        this.principalAmount = principalAmount;
        this.interestAmount = interestAmount;
        this.totalRepayableAmount = totalRepayableAmount;
        this.monthlyInstallment = monthlyInstallment;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public double getInterestAmount() {
        return interestAmount;
    }

    public double getTotalRepayableAmount() {
        return totalRepayableAmount;
    }

    public double getMonthlyInstallment() {
        return monthlyInstallment;
    }
}
