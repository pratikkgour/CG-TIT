import java.util.Scanner;

public class ParcelPriority {

    static int calculateScore(String fragile, String perishable, String express, int distance) {
        int score = 0;

        if (fragile.equalsIgnoreCase("yes")) {
            score += 40;
        }
        if (perishable.equalsIgnoreCase("yes")) {
            score += 50;
        }
        if (express.equalsIgnoreCase("yes")) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }

        return score;
    }

    static String getTier(int score) {
        if (score >= 80) {
            return "Tier-1 Urgent";
        } else if (score >= 40) {
            return "Tier-2 Fast";
        } else {
            return "Tier-3 Standard";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String fragile = sc.next();
        String perishable = sc.next();
        String express = sc.next();
        int distance = sc.nextInt();

        int score = calculateScore(fragile, perishable, express, distance);
        System.out.println("Priority Score: " + score + " | Tier: " + getTier(score));
    }
}
