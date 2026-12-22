import java.util.Scanner;

public class AirConditioner {

    static String getMode(char season, int temp) {

        if (season == 'S') {
            if (temp > 28) {
                return "High Cool";
            } else if (temp >= 23) {
                return "Eco Cool";
            } else {
                return "Fan Only";
            }
        } else if (season == 'W') {
            if (temp < 16) {
                return "High Heat";
            } else if (temp <= 22) {
                return "Eco Heat";
            } else {
                return "Fan Only";
            }
        }

        return "Invalid Season";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().toUpperCase().charAt(0);
        int temp = sc.nextInt();

        String mode = getMode(season, temp);

        if (mode.equals("Invalid Season")) {
            System.out.println(mode);
            return;
        }

        String name = (season == 'S') ? "Summer" : "Winter";

        System.out.println("Season: " + name + " | Temp: "
                + temp + " C " + " Mode: " + mode);
    }
}