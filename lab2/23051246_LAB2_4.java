import java.util.*;

class occurrence {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    
    System.out.print("Enter the number of elements: ");
    int size = sc.nextInt();
		
    int[] numbers = new int[size];

       
    System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

   System.out.println("occurences of each numbers");

for(int i=0 ; i < size ; i++){
   
   boolean counted = false;
  for(int j=0; j < i; j++){
		if(numbers[i] == numbers[j]){
			counted = true;
			break;
		}
    }
   if(!counted){
	   int count = 0;
	for(int k = i; k < size; k++){
		if(numbers[i] == numbers[k]){
			count++;
		}
	  }	
System.out.println(numbers[i] + ": "+ count);
			}
		}			
		
	  }      
	} 