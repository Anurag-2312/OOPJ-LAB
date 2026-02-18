import java.util.*;

class Student {
    int roll;
    String name;
    double cgpa;

    Student(int roll, String name, double cgpa) {
        this.roll = roll;
        this.name = name;
        this.cgpa = cgpa;
    }
}

 class student1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        Student lowest = null;

    for (int i = 0; i < n; i++) {
            System.out.print("Enter roll, name, and CGPA: ");
            int roll = sc.nextInt();
			sc.nextLine();
            String name = sc.nextLine();
            double cgpa = sc.nextDouble();
            Student student = new Student(roll, name, cgpa);
            if (lowest == null || cgpa < lowest.cgpa)
			{
			lowest = student;
			} 
		}

        System.out.println("Student with lowest CGPA: " + lowest.name);
    }
}
