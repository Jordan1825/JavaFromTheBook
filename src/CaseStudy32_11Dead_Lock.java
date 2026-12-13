public class CaseStudy32_11Dead_Lock {
    public static void main (String[] args) {

        DeadlockTask taskA = new DeadlockTask(lock1, lock2, "Thread A");
        Thread threadA = new Thread(taskA);

        DeadlockTask taskB = new DeadlockTask(lock2, lock1, "Thread B");
        Thread threadB = new Thread(taskB);

        threadA.start();
        threadB.start();

    }
    static Object lock1 = new Object();
    static Object lock2 = new Object();

}

class DeadlockTask implements Runnable {
    private Object first;
    private Object second;
    private String name;

    public DeadlockTask(Object first, Object second, String name) {
        this.first = first;
        this.second = second;
        this.name = name;


    }

    @Override
    public void run() {
        synchronized (first) {
            System.out.println(name + " grabbed the second key!");


            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
              System.out.print("It cannot sleep.");
            }

            synchronized (second) {
                System.out.print(name + " grabbed first key!");
            }

        }
    }
}
