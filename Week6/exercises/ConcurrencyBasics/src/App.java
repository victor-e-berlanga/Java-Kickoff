import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class App {
    public static void main(String[] args) throws InterruptedException {
        Queue<String> orders = new ConcurrentLinkedQueue<>();
        orders.add("A-101");
        orders.add("A-102");
        orders.add("A-103");

        Counter counter = new Counter();
        Runnable work = () -> {
            String order;
            while ((order = orders.poll()) != null) {
                System.out.println(Thread.currentThread().getName() + " atendió " + order);
                counter.increment();
            }
        };

        Thread first = new Thread(work, "Trabajador 1");
        Thread second = new Thread(work, "Trabajador 2");
        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("Pedidos atendidos: " + counter.getTotal());
    }

    private static class Counter {
        private int total;

        public synchronized void increment() {
            total++;
        }

        public int getTotal() {
            return total;
        }
    }
}
