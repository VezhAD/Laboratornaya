public class SecondThread extends Thread {

    public SecondThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        try {
            System.out.println(getName() + " начинает работу после первого потока");

            for (int i = 1; i <= 3; i++) {
                System.out.println(getName() + ": Действие " + i);
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
