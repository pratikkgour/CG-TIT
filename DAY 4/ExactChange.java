import java.util.Scanner;

public class ExactChange {

    static void calculateChange(int paid, int fare) {

        int change = paid - fare;

        if (change < 0) {
            System.out.println("Insufficient Amount");
            return;
        }

        System.out.println("Change Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {

            int count = change / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count);

                change = change % notes[i];

                if (change > 0) {
                    System.out.print(" | ");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int paid = sc.nextInt();
        int fare = sc.nextInt();

        calculateChange(paid, fare);
    }
}