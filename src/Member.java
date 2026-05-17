public class Member {

    private String memberNumber;
    private String fullName;
    private double monthlySalary;
    private double existingLoanBalance;
    private int membershipMonths;
    private int creditScore;
    private boolean employed;

    public Member(String memberNumber,
                  String fullName,
                  double monthlySalary,
                  double existingLoanBalance,
                  int membershipMonths,
                  int creditScore,
                  boolean employed) {

        this.memberNumber = memberNumber;
        this.fullName = fullName;
        this.monthlySalary = monthlySalary;
        this.existingLoanBalance = existingLoanBalance;
        this.membershipMonths = membershipMonths;
        this.creditScore = creditScore;
        this.employed = employed;
    }

    public String getMemberNumber() {
        return memberNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double getExistingLoanBalance() {
        return existingLoanBalance;
    }

    public int getMembershipMonths() {
        return membershipMonths;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public boolean isEmployed() {
        return employed;
    }

    public boolean isEligibleByMembershipDuration() {
        return membershipMonths >= 6;
    }

    public boolean isCreditScoreAcceptable() {
        return creditScore >= 600;
    }
}