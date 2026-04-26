package concurrency;

public class CounterB extends Thread {
  private final String name;
  private int count;
  private final int limit;

  public CounterB(String name, int limit) {
    this.name = name;
    count = 0;
    this.limit = limit;
  }

  private static void printThread(String msg) {
    System.out.println(String.format("thread %s: %s",
        Thread.currentThread().getName(), msg));
  }

  @Override
  public void run() {
    while (count < limit) {
      count++;
      printThread(name + ": " + count);
    }
  }

  public static void main(String[] args) {
    printThread("At start of main()");
    CounterB counter1 = new CounterB("Counter B", 5);
    counter1.start();
  }
}
