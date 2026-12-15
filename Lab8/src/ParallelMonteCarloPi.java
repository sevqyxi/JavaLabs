import java.util.Random;

public class ParallelMonteCarloPi {
    static final long ITERATIONS = 1_000_000_000L;

    public static void main(String[] args) throws InterruptedException {

        int threads = Integer.parseInt(args[0]);
        Thread[] workers = new Thread[threads];
        long[] results = new long[threads];
        long start = System.nanoTime();

        for (int i = 0; i < threads; i++) {
            int index = i;
            long count = ITERATIONS / threads;

            if (i == threads - 1) {
                count += ITERATIONS % threads;
            }
            long iterations = count;

            workers[i] = new Thread(() -> {
                Random random = new Random(index);
                long inside = 0;

                for (long j = 0; j < iterations; j++) {
                    double x = random.nextDouble();
                    double y = random.nextDouble();

                    if (x * x + y * y <= 1) {
                        inside++;
                    }
                }

                results[index] = inside;
            });

            workers[i].start();
        }

        long total = 0;

        for (int i = 0; i < threads; i++) {
            workers[i].join();
            total += results[i];
        }

        double pi = 4.0 * total / ITERATIONS;
        double time = (System.nanoTime() - start) / 1_000_000.0;

        System.out.printf("PI is %.5f%n", pi);
        System.out.println("THREADS " + threads);
        System.out.printf("ITERATIONS %,d%n", ITERATIONS);
        System.out.printf("TIME %.2fms%n", time);
    }
}