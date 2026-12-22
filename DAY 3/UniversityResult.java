import java.util.Scanner;

public class UniversityResult {

    static String getStanding(int a, int b, int c, double score) {
        if (a < 40 || b < 40 || c < 40) {
            return "Fail";
        } else if (score >= 8.5 && a >= 50 && b >= 50 && c >= 50) {
            return "First Division with Distinction";
        } else if (score >= 6.0) {
            return "First Division";
        } else {
            return "Pass";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double percentage = (a + b + c) / 3.0;
        double score = percentage / 10.0;
        String standing = getStanding(a, b, c, score);

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);
    }
}
