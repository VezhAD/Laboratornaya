public class RunnableTask implements Runnable {
//Задание 2
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(
                        "Задача в потоке " + Thread.currentThread().getName()
                                + ": шаг " + i
                );
                Thread.sleep(300); // пауза 300 мс
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
