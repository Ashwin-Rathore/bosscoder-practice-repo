package Bosscoder_Module_2.Session5_8Aug.Hashing;

public class MultiplicationTwoNumRecursion {

  public int mul(int a, int b) {
    if (a < 1)
      return 0;
    return b + mul(a - 1, b);
  }

  public static void main(String[] args) {
    MultiplicationTwoNumRecursion m = new MultiplicationTwoNumRecursion();
    System.out.println(m.mul(3, 6));
  }

}
