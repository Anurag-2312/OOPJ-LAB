import java.util.*;

class overloadingrect {
    int length, breadth;

    overloadingrect() {
        this.length = 0;
        this.breadth = 0;
    }

    overloadingrect(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int area() {
        return length * breadth;
    }
}

class overloading {
    public static void main(String[] args) {
        
		overloadingrect rect1 = new overloadingrect();
        System.out.println("Area with default values: " + rect1.area());
       
	   Scanner sc = new Scanner(System.in);
        System.out.print("Enter length and breadth: ");
        int l = sc.nextInt();
		int b = sc.nextInt();
        overloadingrect rect2 = new overloadingrect(l, b);
        System.out.println("Area with user input: " + rect2.area());
    }
}
