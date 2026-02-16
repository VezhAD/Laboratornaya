public class SimpleThread extends  Thread{
    //Задание 1
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(
                        "Поток  " + getName() + ": итерация " + i
                );
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
