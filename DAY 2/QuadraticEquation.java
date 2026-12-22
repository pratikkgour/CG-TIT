import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation");
            return;
        }

        double d = b * b - 4 * a * c;
        System.out.printf("Discriminant: %.2f | Nature: ", d);

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (d == 0) {
            double root = -b / (2 * a);
            System.out.println("Repeated Real Root");
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.println("Complex (No Real Roots)");
        }
    }
}
