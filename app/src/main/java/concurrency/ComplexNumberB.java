package concurrency;

import static concurrency.Utilities.printThread;

public class ComplexNumberB {
  private int real;
  private int imaginary;

  public ComplexNumberB(int real, int imaginary) {
    this.real = real;
    this.imaginary = imaginary;
  }

  public void negate() {
    printThread("At start of negate()");
    real = -real;
    imaginary = -imaginary;
    printThread("At end of negate()");
  }

  @Override
  public String toString() {
    return String.format("%d + %di", real, imaginary);
  }

  public static void main(String[] args) {
      ComplexNumberB c = new ComplexNumberB(1, 1);
      printThread("Original: " + c);
      new Thread(c::negate).start(); // easy way to create thread
      printThread("Negated: " + c);
  }
}