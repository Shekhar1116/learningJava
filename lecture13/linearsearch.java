package lecture13;

import java.util.Arrays;
import java.util.Scanner;

public class linearsearch {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        int[] arr= new int[5];
        for(int i=0; i<arr.length; i++){
            arr[i]= in.nextInt();
        }System.out.println(Arrays.toString(arr));

        System.out.print("enter the number which you want to search: ");
        int n =in.nextInt();

        linearsearch(arr,n);
    
    }

    static void linearsearch(int[] ar, int x ){
        // for(int i=0; i<ar.length; i++){
        //     if(ar[i]==x){
        //         System.out.println("I found it at the index: "+i);
        //     }  else{
        //         System.out.println("I am unable to find that given number.");
        //     }
            
        // }
        int i = 0;
        
        while( i<ar.length){
            if (ar[i]==x){
                System.out.println("the number is found at the index: "+i);
            }
            i++;
        }
               
    }
}
