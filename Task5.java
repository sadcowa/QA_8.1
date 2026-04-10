import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Empty input");
            scanner.close();
            return;
        }
        String text = scanner.nextLine();
        String result = text.replace(" ", "");
        System.out.println("Text without spaces: " + result);
        scanner.close();
    }
}
