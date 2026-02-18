class Thread1 extends Thread {
    int sleepTime;

    Thread1(int i) {
        sleepTime = i;
    }

    public void run() {
        String s[] = { "I", "Love", "Java", "Very", "Much" };

        for (int i = 0; i < s.length; i++) {
            System.out.println(getName() + ": " + s[i]);
            try {
                Thread.sleep(sleepTime);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class ques2 {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1(500);  // Thread 1 with 500ms delay
        Thread1 t2 = new Thread1(1000); // Thread 2 with 1000ms delay

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        // Start first thread
        t1.start();

        try {
            // Wait for t1 to finish before starting t2
            t1.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // Start second thread after t1 completes
        t2.start();
    }
}
