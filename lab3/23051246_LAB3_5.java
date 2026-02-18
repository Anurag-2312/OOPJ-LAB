import java.util.*;

class Shape {
    double area(double radius) {
        return Math.PI * radius * radius;
    }

    double area(double base, double height) {
        return 0.5 * base * height;
    }

    int area(int side) {
        return side * side;
    }
}

class area {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        
		Shape shape = new Shape();
       
	    System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        System.out.println("Area of Circle: " + shape.area(radius));
        
		System.out.print("Enter base and height: ");
        double base = sc.nextDouble(); 
		double height = sc.nextDouble();
        System.out.println("Area of Triangle: " + shape.area(base, height));
        
		System.out.print("Enter side: ");
        int side = sc.nextInt();
        System.out.println("Area of Square: " + shape.area(side));
    }
}
