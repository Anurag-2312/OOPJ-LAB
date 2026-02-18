import java.util.*;

class diagonalsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    int[][] matrix = new int[3][3];

   System.out.println("Enter the elements of the 3x3 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

   int lsum = 0;
   int rsum = 0;

      
    for (int i = 0; i < 3; i++) {
            lsum += matrix[i][i]; 
        }
		
    for (int i = 0; i < 3; i++) {
            rsum += matrix[i][2 - i]; 
        }

        System.out.println("Left Diagonal Sum = " + lsum);
        System.out.println("Right Diagonal Sum = " + rsum);

 
    }
}
