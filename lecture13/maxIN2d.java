package lecture13;

import java.util.Arrays;
import java.util.Scanner;

public class maxIN2d {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        int[][] arr = new int[3][3];
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=in.nextInt();
            }
        }
        for (int[] element : arr)
            System.out.println(Arrays.toString(element));

           int ans= maxValue(arr);
           System.out.println(ans);
    }
    static int maxValue(int[][] arr){
        int max = Integer.MIN_VALUE;
        for(int[]a: arr){
            for(int elemnt: a){
                if(elemnt>max){
                    max=elemnt;
                }
            }
        }
        return max; 
    }
}
