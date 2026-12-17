package task2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CircularBuffer buffer1 = new CircularBuffer(10);
        CircularBuffer buffer2 = new CircularBuffer(10);
        for (int i = 1; i <= 5; i++) {
            int id = i;
            Thread thread = new Thread(() -> {
                int number = 1;
                try {
                    while (true) {
                        String message = "Потік №" + id + " згенерував повідомлення " + number;
                        buffer1.put(message);
                        number++;
                    }
                } catch (InterruptedException e) {
                    return;
                }
            });

            thread.setDaemon(true);
            thread.start();
        }

        for (int i = 6; i <= 7; i++) {
            int id = i;
            Thread thread = new Thread(() -> {
                try {
                    while (true) {
                        String message = buffer1.get();
                        buffer2.put("Потік №" + id + " переклав повідомлення: " + message);
                    }
                } catch (InterruptedException e) {
                    return;
                }
            });
            thread.setDaemon(true);
            thread.start();
        }
        for (int i = 0; i < 100; i++) {
            System.out.println(buffer2.get());
        }
    }
}