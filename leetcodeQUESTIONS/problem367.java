package leetcodeQUESTIONS;

// PROBLEM NUMBER 367:--

// https://leetcode.com/problems/valid-perfect-square/


public class problem367 {
    public static void main(String[] args) {
        int num = 69;
        System.out.println(isPerfectSquare(num));
    }
   
   static  boolean isPerfectSquare(int num) {
        if(num==1) return true;     /* 1. In this code there ia an edge case which is 1.
                                       2. In this question we also to foucs on time reduction to run this code                              */
        int start =1;
        int end = num;
        while(start<=end){
        int mid = start + (end-start)/2;
        long square = mid*mid;
        if(square==num){
            return true;
        }else if(square>num){
            end = mid-1;
         }else{
            start =  mid + 1;
         }
       }
       return false;
    }
}
