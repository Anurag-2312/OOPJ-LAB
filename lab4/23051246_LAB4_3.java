import java.util.*;

class Apple {
	
	void show() {
		System.out.println("This is an Apple");
	}
	
}

class Banana extends Apple {
	
	void show() {
		System.out.println("This is a Banana");
	}
}

class Cherry extends Apple {
	
	void show() {
		System.out.println("This is a Cherry");
	}
}

class ques3{
	public static void main(String args[]){
	
	Apple fruit;
		
		fruit = new Apple();
		fruit.show();		
				
		fruit = new Banana();
	    fruit.show();
				
		fruit = new Cherry();
		fruit.show();		
				
	}
}
