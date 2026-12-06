package Bosscoder_Module_2.Session5_8Aug.Hashing;

public class FiboByRecursion {

  public int fib(int n) {
    if (n == 0)
      return 0;
    if (n == 1)
      return 1;
    return fib(n - 1) + fib(n - 2);
  }

  public long fibWithFor(int n) {
    
    long num0 = 0;
    long num1 = 1;
    long num=0;
    for (int a = 2; a <= n; a++) {
    num = num0+num1;
    num0 = num1;
    num1 = num;
    }
    return num;
  }

  public static void main(String[] args) {
    FiboByRecursion fb = new FiboByRecursion();
    System.out.println(fb.fib(20));

    System.out.println(fb.fibWithFor(20));

  }
}
