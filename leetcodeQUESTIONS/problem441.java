package leetcodeQUESTIONS;

// PROBLEM NUMBER 441:---

//https://leetcode.com/problems/arranging-coins/description/

public class problem441 {
    public static void main(String[] args) {
        int n = 20;
        
        System.out.println(arrangeCoins(n));
    }
    static int arrangeCoins(int n) {
       int start =0; 
       int end  = n;
       while(start<=end){
        int mid = start + ( end - start )/2;
        long  usedCoin = (long)mid*(mid+1)/2;
        if(usedCoin == n){
            return mid;
        }else if(usedCoin<n){
            start = mid + 1;
         }else{
            end = mid -1;
         }
       }
       return end;
    }
    
}
