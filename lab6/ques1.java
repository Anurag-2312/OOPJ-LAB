public class ques1 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        try {
            System.out.println(numbers[6]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index not found");
        }
    }
}
