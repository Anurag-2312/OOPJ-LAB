import java.util.*;

class Account {
	int acc_no;
	double balance;
	
	void input() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter account number:");
		acc_no = sc.nextInt();
		System.out.println("Enter balance:");
		balance = sc.nextDouble();
	}
	
	void disp() {
		System.out.println("Account no = "+acc_no);
		System.out.println("Balance = "+balance);
	}
	
}

class Person extends Account {
	String name, aadhar_no;
	
	void input() {
        super.input(); 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name:");
        name = sc.nextLine();
        System.out.print("Enter aadhar number:");
        aadhar_no = sc.nextLine();
    }
	
	void disp() {
		super.disp();
        System.out.println("Name: " + name);
        System.out.println("Aadhar Number: " + aadhar_no);
    }
}


class ques4{
	public static void main(String args[]){
		System.out.println("Enter the total number of persons:");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Person arr[] = new Person[n];
		for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Person "+(i+1)+":");
            arr[i] = new Person();
            arr[i].input();
        }
		
		System.out.println("\nDetails of all persons are:");
        for (int i = 0; i < n; i++) {
            System.out.println("\nFor Person "+(i+1)+":");
            arr[i].disp();
        }
	}
}