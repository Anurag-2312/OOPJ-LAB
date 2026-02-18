import java.util.Scanner;

class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

class NumberProcessor {
    public void ProcessInput(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("Number should be positive");
        } else {
            System.out.println("Double value: " + (number * 2));
        }
    }
}

public class ques1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        NumberProcessor processor = new NumberProcessor();
        try {
            processor.ProcessInput(number);
        } catch (NegativeNumberException e) {
            System.out.println("Exception occurred: " + e);
        }
        sc.close();
    }
}
