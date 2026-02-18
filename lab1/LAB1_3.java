import java.util.*;

public class LAB1_3 {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter the day number ");
        int dayNo = sc.nextInt();

       
        String dayName;
        switch (dayNo) {
            case 1:
                dayName = "Sunday";
                break;
            case 2:
                dayName = "Monday";
                break;
            case 3:
                dayName = "Tuesday";
                break;
            case 4:
                dayName = "Wednesday";
                break;
            case 5:
                dayName = "Thursday";
                break;
            case 6:
                dayName = "Friday";
                break;
            case 7:
                dayName = "Saturday";
                break;
            default:
                dayName = "Invalid day number. Please enter a number between 1 and 7.";
        }

        
        System.out.println("Weekday: " + dayName);
    }
}
