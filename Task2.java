import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount in dollars: ");
        double dollars = scanner.nextDouble();
        if (dollars < 0) {
            System.out.println("Amount can't be negative");
            scanner.close();
            return;
        }
        double rate = 0.85;
        double euro = dollars * rate;
        System.out.println("Amount in euro: " + euro);
        scanner.close();
    }
}
