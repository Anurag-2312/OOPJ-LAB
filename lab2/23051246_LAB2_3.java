import java.util.*;


 class sort {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        
    System.out.print("Enter the number of elements: ");
    int size = sc.nextInt();

     
    int[] numbers = new int[size];

       
 System.out.println("Enter " + size + " numbers:");
    for (int i = 0; i < size; i++) {
        numbers[i] = sc.nextInt();
     }

        
    Arrays.sort(numbers);

       
    System.out.println("Sorted numbers:");
    for (int num : numbers) {
         System.out.print(num + " ");
        }
    }
}
