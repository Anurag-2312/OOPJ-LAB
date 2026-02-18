import java.util.*;

interface Salary {
    double earnings(double basic);
    double deductions(double basic);
    double bonus(double basic);
}

class Manager implements Salary {

public double earnings(double basic) {
      return basic + 0.8 * basic + 0.15 * basic; 
    }
public double deductions(double basic) {
        return 0.12 * basic; 
    }
public double bonus(double basic) {
        throw new Exception("Bonus not implemented for Manager");
    }
}
class Substaff extends Manager {
    public double bonus(double basic) {
        return 0.5 * basic; 
    }
}
class ques3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the basic salary: ");
       double basicSalary = sc.nextDouble();

       Substaff substaff = new Substaff();
       double earnings = substaff.earnings(basicSalary);
       double deductions = substaff.deductions(basicSalary);
       double bonus = substaff.bonus(basicSalary);

       System.out.println("Earnings - " + earnings);
       System.out.println("Deduction - " + deductions);
       System.out.println("Bonus - " + bonus);
    }
}
