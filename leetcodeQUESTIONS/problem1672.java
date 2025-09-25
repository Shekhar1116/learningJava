package leetcodeQUESTIONS;

//      PROBLEM NUMBER 1672 
// https://leetcode.com/problems/richest-customer-wealth/description/
public class problem1672 {
    public static void main(String[] args) {
            int[][] arr={
                {1, 2, 3},
                {3, 2, 1},
            };
        
           int money= maximumWealth(arr);
           System.out.println(money);
       
    }
    static int maximumWealth(int[][] accounts) {
       
        int max = Integer.MIN_VALUE;
        for (int[] account2 : accounts) {
            int sum =0;
            for (int element : account2) {
                
                sum=sum+element;
            }
           if(sum>max){
            max=sum;
           }
        }
        return max;
    }
    }

