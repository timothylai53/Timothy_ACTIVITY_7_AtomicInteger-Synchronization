public class CompareThread {

    public static void main(String[] args) throws InterruptedException {

        // normal threads
        long tStart = System.nanoTime();

        Thread[] normalArr = new Thread[10];
        for (int i = 0; i < 10; i++) {
            normalArr[i] = new NormalThread();
            normalArr[i].start();
        }
        for (int i = 0; i < 10; i++) {
            normalArr[i].join();
        }

        long tEnd = System.nanoTime();
        double normal = (tEnd - tStart) / 1000000000.0;

        // sync threads
        long sStart = System.nanoTime();

        Thread[] syncArr = new Thread[10];
        for (int i = 0; i < 10; i++) {
            syncArr[i] = new SynchronizedThread();
            syncArr[i].start();
        }
        for (int i = 0; i < 10; i++) {
            syncArr[i].join();
        }

        long sEnd = System.nanoTime();
        double sync = (sEnd - sStart) / 1000000000.0;


        // result
        System.out.println("Normal thread = " + normal + " seconds");
        System.out.println("Synchronized thread = " + sync + " seconds");
    }
}

// normal thread
class NormalThread extends Thread {
    public void run() {
        for (int i = 0; i < 1000000; i++) {
            int x = i + 1;
        }
    }
}

// synchronized thread
class SynchronizedThread extends Thread {

    private static final Object LOCK = new Object();

    public void run() {
        synchronized (LOCK) {
            for (int i = 0; i < 1000000; i++) {
                int x = i + 1;
            }
        }
    }
}
