package practice;

import java.util.Arrays;
import java.util.Scanner;
public class sorting {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int []arr=new int[5];
        for(int i=0; i<arr.length; i++ ){
            arr[i]=in.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        sorting(arr);
    }

    static void sorting(int[]ar){
        int first=ar[0];
        for(int i=0; i<ar.length; i++){
            if(first>ar[i]){
            int temp = ar[i];
                ar[i]= first;
                first=temp;

            }
        }
        System.out.println(Arrays.toString(ar));
    }
}
