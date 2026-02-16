public class MyThread extends Thread {

    private final int delay;

    public MyThread(String name, int delay) {
        super(name);
        this.delay = delay;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " выполняется, шаг " + i);
                Thread.sleep(delay);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
