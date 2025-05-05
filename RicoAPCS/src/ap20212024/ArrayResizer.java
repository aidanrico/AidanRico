package ap20212024;

public class ArrayResizer {
    public static boolean isNonZeroRow(int[][] array2D, int r) {
        for (int val : array2D[r]) {
            if (val == 0) return false;
        }
        return true;
    }

    public static int[][] resize(int[][] array2D) {
        int count = 0;
        for (int r = 0; r < array2D.length; r++) {
            if (isNonZeroRow(array2D, r)) count++;
        }

        int[][] result = new int[count][];
        int index = 0;
        for (int r = 0; r < array2D.length; r++) {
            if (isNonZeroRow(array2D, r)) {
                result[index] = array2D[r];
                index++;
            }
        }
        return result;
    }
}