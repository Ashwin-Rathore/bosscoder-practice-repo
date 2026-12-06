package Bosscoder_Module_2.Session5_8Aug.Hashing;

public class PalindromeRecursive {

  public boolean palind(String s) {
    int start = 0;
    int end = s.length() - 1;
    return recursiveCall(s, start, end);
  }

  public boolean recursiveCall(String s, int start, int end) {
      if(start>=end) return true;
      if (s.charAt(start) != s.charAt(end)) {
        return false;
      }
    
    return recursiveCall(s, start + 1, end - 1);

  }

  public static void main(String[] args) {
    PalindromeRecursive m = new PalindromeRecursive();
   System.out.println(m.palind("ABBA")); 
  }
}
