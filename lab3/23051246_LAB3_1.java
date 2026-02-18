import java.util.*;

class Box {
    int length, width, height;

    Box(int length, int width, int height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    int volume() {
        return length * width * height;
    }
}

class box1 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter length, width, and height: ");
        int l = sc.nextInt();
		int w = sc.nextInt();
		int h = sc.nextInt();
        Box box = new Box(l, w, h);
        System.out.println("Volume: " + box.volume());
    }
}
