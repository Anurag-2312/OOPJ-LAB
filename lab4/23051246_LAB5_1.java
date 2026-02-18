import java.util.Scanner;

abstract class Student {
    int rollNo;
    long regNo;

 void getInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Roll Number: ");
        rollNo = scanner.nextInt();
        System.out.print("Enter Registration Number: ");
        regNo = scanner.nextLong();
    }
 abstract void course();
}

class Kiitian extends Student {
    String courseName; 

  void course() {
        courseName = "B.Tech. (Computer Science & Engg)";
    }
   void disp() {
     System.out.println("Roll Number: " + rollNo);
     System.out.println("Registration Number: " + regNo);
     System.out.println("Course: " + courseName);
    }
}

class ques5 {
    public static void main(String[] args) {
        
     Kiitian student = new Kiitian();
	 student.getInput();
     student.course();
	 System.out.println("\nDetails of the student:");
     student.disp();
    }
}
