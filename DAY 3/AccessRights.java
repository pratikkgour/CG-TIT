import java.util.Scanner;

public class AccessRights {

    static String checkPermission(int code, int flag) {
        if ((code & flag) != 0) {
            return "Yes";
        }
        return "No";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();

        String view = checkPermission(code, 1);
        String edit = checkPermission(code, 2);
        String delete = checkPermission(code, 4);

        System.out.println("Code " + code + " -> View: " + view
                + " | Edit: " + edit + " | Delete: " + delete);
    }
}
