import java.util.Scanner;

public class WaterBill {

    static double calculateCharge(double usage) {

        if (usage <= 20) {
            return usage * 15;
        } else if (usage <= 50) {
            return 20 * 15 + (usage - 20) * 28;
        } else {
            return 20 * 15 + 30 * 28 + (usage - 50) * 42;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double usage = sc.nextDouble();

        double charge = calculateCharge(usage);
        double rebate = 0;
        double levy = 0;

        if (usage < 15) {
            rebate = 100;
        } else if (usage > 60) {
            levy = charge * 0.12;
        }

        double total = charge + levy - rebate;

        System.out.println("Usage Charge: Rs "+ charge);

        if (rebate > 0) {
            System.out.println("Rebate: Rs "+ rebate);
        } else if (levy > 0) {
            System.out.println("Levy: Rs "+ levy);
        }

        System.out.println(" | Total: Rs "+ total);
    }
}