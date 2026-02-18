class SharedResource {
    synchronized void display(String message) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + message + " " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

class MyThread extends Thread {
    SharedResource resource;
    String message;

    MyThread(SharedResource res, String msg) {
        this.resource = res;
        this.message = msg;
    }

    public void run() {
        resource.display(message);
    }
}

public class ques1 {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        MyThread t1 = new MyThread(resource, "Thread-1 is running");
        MyThread t2 = new MyThread(resource, "Thread-2 is running");

        t1.start();
        t2.start();
    }
}
