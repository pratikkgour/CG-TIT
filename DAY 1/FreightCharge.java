import java.util.Scanner;

public class FreightCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().toUpperCase().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        int rate;
        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid zone");
                return;
        }

        double base = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = base * 0.10;
        }
        if (hazardous.equalsIgnoreCase("yes")) {
            hazardFee = 500;
        }

        double total = base + heavyFee + hazardFee;
        if (priority.equalsIgnoreCase("yes")) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
