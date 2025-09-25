package lecture12;

import java.util.Arrays;
import java.util.Scanner;

public class maxitem {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int []arr=new int[5];
        for(int i=0; i<5; i++){
            arr[i]=in.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        maxs(arr);
    }

    static void maxs(int[] max){
            int maxterm=max[0];
        for(int i =1; i<5; i++){
            
            if(maxterm<max[i]){
                maxterm=max[i];

            }
            
        }System.out.println("maximum number in the array is :: "+ maxterm);
    }
}
