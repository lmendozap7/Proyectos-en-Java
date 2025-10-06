package Debug;

/**
 * Multithreaded example for debugging demo.
 * 
* @author vaughn
 */
public class ThreadedCounter {

    /**
     * thread sleep delay interval for CountThread
     */
    private static long delay = 500;
    /**
     * number of iterations for 1st instance of CountThread
     */
    private static int maxcount = 20;

    /**
     * inner class object to run as a separate thread
     */
    private class CountThread implements Runnable {

        /**
         * number of iterations for CountThread
         */
        private int maxcount = 1000;
        /**
         * identifying name for instance of CountThread
         */
        private String countName;
        /**
         * iteration counter
         */
        private int count;

        /**
         * CountThread constructor
         */
        public CountThread(String name, int maxcount) {
            super();
            this.maxcount = maxcount;
            this.countName = name;
            new Thread(this).start();
        }

        /**
         * run method for thread
         */
        public void run() {
            for (count = 0; count < maxcount; count++) {
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                }
                System.out.println(countName + " = " + count);
            }
        }
    }

    /**
     * ThreadedCounter constructor
     */
    public ThreadedCounter(String name, int limit) {
        System.out.println(name + " limit = " + limit);
        CountThread ct = new ThreadedCounter.CountThread(name, limit);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        new ThreadedCounter("1st", maxcount);
        new ThreadedCounter("2nd", 10);
    }
}
