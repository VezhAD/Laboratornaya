public class NamedThread extends Thread {


    public NamedThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        try {
            System.out.println("Поток " + getName() + " начинает работу");


            for (int i = 1; i <= 4; i++) {
                System.out.println("Поток " + getName() + ": выполнение " + i);
                Thread.sleep(400);
            }

            System.out.println("Поток " + getName() + " завершил работу");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
