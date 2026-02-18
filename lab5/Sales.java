package Marketing;

import General.Employee;

public class Sales extends Employee {
    
public Sales(int empId, String empName) {
        super(empId, empName);
    }
public double tallowance(double totalEarnings) {
        return 0.05 * totalEarnings; 
    }
}
