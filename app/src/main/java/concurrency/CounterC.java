package concurrency;

public class CounterC extends Thread {
  private final String name;
  private int count;
  private final int limit;

  public CounterC(String name, int limit) {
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
    CounterC counter1 = new CounterC("Counter C", 3);
    counter1.start();
    printThread("At end of main()");
  }
}