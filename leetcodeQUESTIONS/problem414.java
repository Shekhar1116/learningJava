package leetcodeQUESTIONS;

// PROBLEM NUMBER 414:----

//https://leetcode.com/problems/third-maximum-number/submissions/1644417000/

public class problem414 {
    public static void main(String[] args) {
        int[] nums = {1, 3, 2, 2, 4};
       
    }

    
   static int thirdMax(int[] nums) {
        Long first = null, second = null, third = null;

        for (int num : nums) {
            long n = (long) num;

            if ((first != null && n == first) || 
                (second != null && n == second) || 
                (third != null && n == third)) {
                continue;
            }

            if (first == null || n > first) {
                third = second;
                second = first;
                first = n;
            } else if (second == null || n > second) {
                third = second;
                second = n;
            } else if (third == null || n > third) {
                third = n;
            }
        }

        return third == null ? first.intValue() : third.intValue();
    }
}


