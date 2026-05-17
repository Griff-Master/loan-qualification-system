public class Main {

    public static void main(String[] args) {

        LoanService loanService = new LoanService();

        // TEST CASE 1 - SUCCESSFUL APPROVAL
        Member member1 = new Member(
                "M001",
                "Kevin Kyei",
                100000,
                20000,
                12,
                720,
                true
        );

        LoanRequest request1 = new LoanRequest(
                300000,
                24,
                "Business Expansion"
        );

        LoanAssessmentResult result1 =
                loanService.assessLoan(member1, request1);

        result1.printResult();


        // TEST CASE 2 - NOT EMPLOYED
        Member member2 = new Member(
                "M002",
                "Brian Otieno",
                80000,
                10000,
                10,
                700,
                false
        );

        LoanRequest request2 = new LoanRequest(
                100000,
                12,
                "School Fees"
        );

        LoanAssessmentResult result2 =
                loanService.assessLoan(member2, request2);

        result2.printResult();


        // TEST CASE 3 - LOW CREDIT SCORE
        Member member3 = new Member(
                "M003",
                "Mercy Wanjiku",
                90000,
                10000,
                15,
                550,
                true
        );

        LoanRequest request3 = new LoanRequest(
                150000,
                18,
                "Medical Bills"
        );

        LoanAssessmentResult result3 =
                loanService.assessLoan(member3, request3);

        result3.printResult();


        // TEST CASE 4 - AMOUNT TOO HIGH
        Member member4 = new Member(
                "M004",
                "James Mwangi",
                50000,
                5000,
                8,
                680,
                true
        );

        LoanRequest request4 = new LoanRequest(
                400000,
                36,
                "Construction"
        );

        LoanAssessmentResult result4 =
                loanService.assessLoan(member4, request4);

        result4.printResult();


        // TEST CASE 5 - EXISTING BALANCE TOO HIGH
        Member member5 = new Member(
                "M005",
                "Faith Njeri",
                80000,
                60000,
                20,
                760,
                true
        );

        LoanRequest request5 = new LoanRequest(
                100000,
                12,
                "Car Purchase"
        );

        LoanAssessmentResult result5 =
                loanService.assessLoan(member5, request5);

        result5.printResult();
    }
}
