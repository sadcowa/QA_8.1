import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double radius = scanner.nextDouble();
        if (radius <= 0) {
            System.out.println("Radius can't be less or equal to 0");
            scanner.close();
            return;
        }
        double area = Math.PI * radius * radius;
        System.out.println("Circle area: " + area);
        scanner.close();
    }
}
