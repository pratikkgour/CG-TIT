import java.util.Scanner;

public class RectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x1 = sc.nextLong();
        long y1 = sc.nextLong();
        long x2 = sc.nextLong();
        long y2 = sc.nextLong();

        long x3 = sc.nextLong();
        long y3 = sc.nextLong();
        long x4 = sc.nextLong();
        long y4 = sc.nextLong();

        long width = Math.min(x2, x4) - Math.max(x1, x3);
        long height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            long area = width * height;
            System.out.println("Zones Overlap: Yes | Overlap Area: " + area + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}
