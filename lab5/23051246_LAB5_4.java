import java.util.*;

interface Employee {
    void getDetails();
}

interface Manager extends Employee {
    void getDeptDetails();
}

class Head implements Manager {
    private int empId;
    private String empName;
    private int deptId;
    private String deptName;

public void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee id: ");
        empId = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter employee name: ");
        empName = sc.nextLine();
    }
 public void getDeptDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter department id: ");
        deptId = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter department name: ");
        deptName = sc.nextLine();
    }
public void displayDetails() {
        System.out.println("Employee id - " + empId);
        System.out.println("Employee name - " + empName);
        System.out.println("Department id - " + deptId);
        System.out.println("Department name - " + deptName);
    }
}
class ques4 {
    public static void main(String[] args) {
        Head head = new Head();
        head.getDetails();
        head.getDeptDetails();
        head.displayDetails();
    }
}
