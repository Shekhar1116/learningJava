package leetcodeQUESTIONS;

// PROBLEM NUMBER 744  :-----

//https://leetcode.com/problems/find-smallest-letter-greater-than-target/submissions/1627340528/

public class problem744 {
      public static void main(String[] args) {
        char[] letters ={'c', 'f', 'j'};
        char target = 'f';
        int ans = nextGreatestLetter(letters, target);
        System.out.println(ans);
      }
      static int nextGreatestLetter(char[] letters, char target){
        int start =0;
        int end = letters.length-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(target<letters[mid]){
                end = mid-1;
            }else  {
                start=mid+1;
            }
            
        }
        return letters[start % letters.length];
      }
}
