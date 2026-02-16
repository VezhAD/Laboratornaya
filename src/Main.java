public class Main {
    public static void main(String[] args) {

        // Задание 1
        System.out.println("\n=== Задание 1 ===");
        SimpleThread simpleThread  = new SimpleThread();
        simpleThread .setName("SimpleThread");
        simpleThread .start();
        try {
            simpleThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Задание 2
        System.out.println("\n=== Задание 2 ===");
        Thread runnableThread  = new Thread(new RunnableTask(), "RunnableTask");
        runnableThread .start();
        try {
            runnableThread .join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

       //Задание 3
        System.out.println("\n=== Задание 3 ===");
        MyThread thread1 = new MyThread("Thread-1", 200);
        Thread thread2 = new Thread(new MyRunnable("Runnable-1", 400));
        Thread thread3 = new Thread(new MyRunnable("Runnable-2", 600));

        thread1.start();
        thread2.start();
        thread3.start();
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //Задание 4
        System.out.println("\n=== Задание 4 ===");
        NamedThread namedThread = new NamedThread("Worker");
        namedThread.start();
        try {
            namedThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //Задание 5
        System.out.println("\n=== Задание 5 ===");
        MaxPriorityThread maxThread = new MaxPriorityThread("Высокоприоритетный поток");
        maxThread.setPriority(Thread.MAX_PRIORITY);

        MinPriorityThread minThread = new MinPriorityThread("Низкоприоритетный поток");
        minThread.setPriority(Thread.MIN_PRIORITY);

        minThread.start();
        maxThread.start();
        try {
            minThread.join();
            maxThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //Задание 6
        System.out.println("\n=== Задание 6 ===");
        FirstThread firstThread = new FirstThread("Первый поток");
        SecondThread secondThread = new SecondThread("Второй поток");

        firstThread.start();

        try {
            firstThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        secondThread.start();

        try {
            secondThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
