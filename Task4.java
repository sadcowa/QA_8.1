import java.util.Arrays;
import java.util.Random;

public class Task4 {
    public static void main(String[] args) {
        int[][] matrix = new int[5][5];
        Random random = new Random();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = random.nextInt(100);
            }
        }
        System.out.println("Matrix before sorting:");
        for (int i = 0; i < matrix.length; i++) {
            System.out.println("Row " + i + ": " + Arrays.toString(matrix[i]));
        }
        System.out.println("\nEach row after sorting:");
        for (int i = 0; i < matrix.length; i++) {
            Arrays.sort(matrix[i]);
            System.out.println("Row " + i + ": " + Arrays.toString(matrix[i]));
        }
        System.out.println("\nRequired elements:");
        for (int i = 0; i < matrix.length; i++) {
            System.out.println("In row " + i + " element " + i + ": " + matrix[i][i]);
        }
    }
}
