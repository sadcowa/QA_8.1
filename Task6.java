import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Please enter aс number");
            scanner.close();
            return;
        }
        int age = scanner.nextInt();
        if (age < 0 || age > 120) {
            System.out.println("Age must be from 0 to 120");
            scanner.close();
            return;
        }
        if (age >= 18) {
            System.out.println("You are an adult");
        } else {
            System.out.println("You are underage");
        }
        scanner.close();
    }
}
