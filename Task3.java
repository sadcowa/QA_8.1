public class Task3 {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            if (i % 2 == 0) {
                numbers[i] = i * 7 + 5;
            } else {
                numbers[i] = 60 - i * 3;
            }
        }
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        System.out.println("Max element: " + max);
    }
}
