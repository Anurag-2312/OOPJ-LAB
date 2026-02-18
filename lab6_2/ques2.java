import java.util.Scanner;

class HrsException extends Exception {
    public HrsException(String message) {
        super(message);
    }
}

class MinException extends Exception {
    public MinException(String message) {
        super(message);
    }
}

class SecException extends Exception {
    public SecException(String message) {
        super(message);
    }
}

class Time {
    private int hours, minutes, seconds;

    public void setTime(int h, int m, int s) throws HrsException, MinException, SecException {
        if (h > 24 || h < 0) {
            throw new HrsException("Hour is not greater than 24 and should be non-negative");
        }
        if (m >= 60 || m < 0) {
            throw new MinException("Minute is not greater than 60 and should be non-negative");
        }
        if (s >= 60 || s < 0) {
            throw new SecException("Second is not greater than 60 and should be non-negative");
        }
        this.hours = h;
        this.minutes = m;
        this.seconds = s;
        System.out.println("Correct Time-> " + hours + ":" + minutes + ":" + seconds);
    }
}

public class ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        int h = sc.nextInt();
        System.out.print("Enter minutes: ");
        int m = sc.nextInt();
        System.out.print("Enter seconds: ");
        int s = sc.nextInt();

        Time t = new Time();
        try {
            t.setTime(h, m, s);
        } catch (HrsException | MinException | SecException e) {
            System.out.println("Exception occurred: " + e);
        }
        
    }
}
