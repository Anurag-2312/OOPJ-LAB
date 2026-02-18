
import java.util.*;

class Sheet {

    double length, width;

    Sheet(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateCost() {
        return length * width * 40;
    }
}

class Box extends Sheet {

    double height;

    Box(double length, double width, double height) {
        super(length, width);
        this.height = height;
    }

    double calculateCost() {
        return length * width * height * 60;
    }
}

class PlasticCost {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length:");
        double length = sc.nextDouble();
        System.out.println("Enter width:");
        double width = sc.nextDouble();

        System.out.println("Enter 1 for Sheet or 2 for Box:");
        int choice = sc.nextInt();

        if (choice == 1) {
            Sheet sheet = new Sheet(length, width);
            System.out.println("Cost of plastic for sheet: " + sheet.calculateCost());
        } else if (choice == 2) {
            System.out.println("Enter height:");
            double height = sc.nextDouble();
            Box box = new Box(length, width, height);
            System.out.println("Cost of plastic for box: " + box.calculateCost());
        } else {
            System.out.println("Invalid choice");
        }

    }
}
