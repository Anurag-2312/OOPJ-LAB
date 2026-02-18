class CounterThread extends Thread {
    private int lower, upper;

    CounterThread(String name, int lower, int upper) {
        super(name);  
        System.out.println("Thread - " + getName());
        this.lower = lower;
        this.upper = upper;
        start();  // Start the thread
    }

    public void run() {
        try {
            for (int i = lower; i <= upper; i++) {
                System.out.println("Counter - " + i);
                Thread.sleep(5);  // 5 ms delay
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + getName());
        }
        System.out.println("Exiting " + getName());
    }
}
public class ques1 {
    public static void main(String[] args) {
        CounterThread counter = new CounterThread("First", 10, 15);  // Create and start thread
    }
}
