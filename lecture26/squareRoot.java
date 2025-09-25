package lecture26;

import java.util.Arrays;

public class squareRoot {
    public static void main(String[] args) {
        int n = 48;
        int[] arr = new int[n];
        for(int i = 0; i<arr.length; i++){
            arr[i] = i;
        }
        System.out.println(Arrays.toString(arr));

        int ans = squareRoot(arr, n);
        System.out.println("Square Root = " +ans);

        
        
    }
    static int squareRoot(int[] arr, int n){
        int i =0;
        int start =0;
        int end = arr.length;
        while(i<arr.length){
            int mid = start + (end - start)/2;
            if(mid * mid == n){
                return mid;
            }
            if(mid*mid > n){
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return -1;

    }
   
}
