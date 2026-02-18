import java.util.Scanner;
public class ques3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter the size of the array: ");
            int size = Integer.parseInt(scanner.nextLine());

            if (size < 0) {
                throw new NegativeArraySizeException("Array size cannot be negative.");
            }
            int[] array = new int[size];
            System.out.println("Array of size " + size + " created successfully.");

            
            System.out.println("Array contents:");
            for (int i = 0; i < size; i++) {
                array[i] = i + 1;
                System.out.print(array[i] + " ");
            }
        } catch (NegativeArraySizeException e) {
            System.out.println("Error found Array size must be positive");
        } catch (NumberFormatException e) {
            System.out.println("error found enter a valid integer.");
        } 
    }
}
