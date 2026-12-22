import java.util.Scanner;

public class LoanApproval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();
        double income = sc.nextDouble();
        double debt = sc.nextDouble();

        String decision;
        if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (score < 750 && debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
    }
}
