import java.util.Scanner;
public class ques4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter four numbers (a, b, c, d): ");
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            int d = scanner.nextInt();

            int numerator = a - c;
            int denominator = d - b;

            if (denominator == 0) {
                throw new ArithmeticException("Division by zero is not allowed.");
            }

            double result = (double) numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error occurred");
        } catch (NumberFormatException e) {
            System.out.println("error found Please enter valid integers.");
        } catch (Exception e) {
            System.out.println("unexpected exception: " + e);
        } 
    }
}
