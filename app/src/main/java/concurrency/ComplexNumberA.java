package concurrency;

import static concurrency.Utilities.printThread;

public class ComplexNumberA {
  private int real;
  private int imaginary;

  public ComplexNumberA(int real, int imaginary) {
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
      ComplexNumberA c = new ComplexNumberA(1, 1);
      printThread("Original: " + c);
      c.negate();
      printThread("Negated: " + c);
  }
}