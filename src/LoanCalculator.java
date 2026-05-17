public class LoanCalculator {

    private static final double INTEREST_RATE = 0.10;

    public double calculateInterest(double amount, double interestRate) {
        return amount * interestRate;
    }

    public double calculateTotalRepayable(double amount,
                                          double interestAmount) {

        return amount + interestAmount;
    }

    public double calculateMonthlyInstallment(double totalRepayableAmount,
                                              int repaymentMonths) {

        return totalRepayableAmount / repaymentMonths;
    }

    public double calculateMaximumLoanAmount(Member member) {
        return member.getMonthlySalary() * 5;
    }

    public LoanBreakdown calculateBreakdown(double amount,
                                            int repaymentMonths) {

        double interest = calculateInterest(amount, INTEREST_RATE);

        double total = calculateTotalRepayable(amount, interest);

        double installment =
                calculateMonthlyInstallment(total, repaymentMonths);

        return new LoanBreakdown(
                amount,
                interest,
                total,
                installment
        );
    }
}
