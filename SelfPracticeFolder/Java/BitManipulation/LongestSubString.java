import java.util.HashSet;
import java.util.Set;

class LongestSubString {
    
  public static  int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<Character>();
        int left =0;
        int right =0;
        int count =0;
        char [] arr = s.toCharArray();

        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])) {
                //if(left<right){
                set.remove(arr[left]);
                set.add(arr[i]);
                left++; 
               //  }
            }
            else {
              set.add(arr[i]);
              right++;
       //       count++;
            }
            
        }
        count = right-left+1;
       return count;
        
    }

    public static void main(String[] args) {
      String s ="abcabcbb";
      
      System.out.println(lengthOfLongestSubstring(s));
      System.out.println("---");
    }
}