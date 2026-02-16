public class MyRunnable implements Runnable {

    private final String name;
    private final int delay;

    public MyRunnable(String name, int delay) {
        this.name = name;
        this.delay = delay;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(name + " выполняется, шаг " + i);
                Thread.sleep(delay);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
