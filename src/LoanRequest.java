public class LoanRequest {

    private double requestedAmount;
    private int repaymentMonths;
    private String loanPurpose;

    public LoanRequest(double requestedAmount,
                       int repaymentMonths,
                       String loanPurpose) {

        this.requestedAmount = requestedAmount;
        this.repaymentMonths = repaymentMonths;
        this.loanPurpose = loanPurpose;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public int getRepaymentMonths() {
        return repaymentMonths;
    }

    public String getLoanPurpose() {
        return loanPurpose;
    }

    public boolean isValidAmount() {
        return requestedAmount > 0;
    }

    public boolean isValidRepaymentPeriod() {
        return repaymentMonths >= 1 && repaymentMonths <= 60;
    }
}
