import java.util.*;

class Plate {
    double length, width;

  Plate(double length, double width) {
       this.length = length;
      this.width = width;
  }
      void display() {
	  System.out.println("Plate: Length = " + length + ", Width = " + width);
	  
    }
}


class Box extends Plate {
    double height;

   Box(double length, double width, double height) {
        super(length, width); 
        this.height = height;
   }
        void display() {
          super.display(); 
        System.out.println("Box: Height = " + height);
	}
    
}

class WoodBox extends Box {
    double thickness;

    public WoodBox(double length, double width, double height, double thickness) {
        super(length, width, height); 
        this.thickness = thickness;
	}
        void display() {
        super.display(); // Call Box's display method
        System.out.println("WoodBox: Thickness = " + thickness);
       }
    
}


class Inheritance {
    public static void main(String[] args) {
       
	  Scanner sc = new Scanner(System.in);

    System.out.println("Enter length:");
    double length = sc.nextDouble();
    System.out.println("Enter width:");
    double width = sc.nextDouble();
    System.out.println("Enter height:");
     double height = sc.nextDouble();
     System.out.println("Enter thickness:");
       double thickness = sc.nextDouble();

        WoodBox woodBox = new WoodBox(length, width, height, thickness);
       woodBox.display();
        
    }
}
