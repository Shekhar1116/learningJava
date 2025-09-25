package lecture12;

import java.util.Arrays;
import java.util.Scanner;

public class revsreofanarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr= new int[5];
        for(int i=0; i<arr.length; i++){
            arr[i]=in.nextInt();
        }
        System.out.println(arr);
        reverse(arr);
        

    }

    static void reverse(int[] revs){
        int[] rev =new int[5];
        for(int i=rev.length; i<=0; i--){
            for(int j=0; j<=i; j++){
                rev[j]= rev[i];
            } 
        }
        
    }
}
 