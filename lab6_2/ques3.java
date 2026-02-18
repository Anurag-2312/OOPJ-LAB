class CheckArgument extends Exception {
    public CheckArgument(String message) {
        super(message);
    }
}

public class ques3 {
    public static void main(String[] args) {
        try {
            if (args.length < 4) {
                throw new CheckArgument("Number of arguments is less than four");
            }

            int sum = 0;
            for (String arg : args) {
                int num = Integer.parseInt(arg);
                sum += num * num;
            }
            System.out.println("Output: " + sum);
        } catch (CheckArgument e) {
            System.out.println("Exception occurred - " + e);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter only numbers.");
        }
    }
}
