class Counter extends Thread {
    static int counter = 0;
    String name;

    Counter(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter++;
            System.out.println(name + " " + counter);
            try {
                Thread.sleep(5);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

public class ques3 {
    public static void main(String[] args) {
        Counter c1 = new Counter("Thread1");
        Counter c2 = new Counter("Thread2");
        Counter c3 = new Counter("Thread3");

        c1.start();
        c2.start();
        c3.start();
    }
}
