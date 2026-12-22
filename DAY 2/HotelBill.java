import java.util.Scanner;

public class HotelBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double rate;
        switch (room) {
            case 'S':
                rate = 2500;
                break;
            case 'D':
                rate = 4000;
                break;
            case 'U':
                rate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }

        if (peak.equalsIgnoreCase("yes")) {
            rate *= 1.25;
        }
        if (weekend.equalsIgnoreCase("yes")) {
            rate += 500;
        }
        if (breakfast.equalsIgnoreCase("yes")) {
            rate += 350;
        }

        double total = rate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
