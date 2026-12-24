public class SaddlePoint {

    static void findSaddlePoint(int[][] arr) {
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            int minCol = 0;
            boolean unique = true;

            for (int j = 1; j < arr[i].length; j++) {
                if (arr[i][j] < arr[i][minCol]) {
                    minCol = j;
                    unique = true;
                } else if (arr[i][j] == arr[i][minCol]) {
                    unique = false;
                }
            }

            if (!unique) {
                continue;
            }

            int min = arr[i][minCol];
            boolean isSaddle = true;

            for (int k = 0; k < arr.length; k++) {
                if (arr[k][minCol] > min) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point: " + min + " at (Row "
                        + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point");
        }
    }

    public static void main(String[] args) {
        int[][] arr = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        findSaddlePoint(arr);
    }
}
