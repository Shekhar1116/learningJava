package lecture12;

import java.util.Arrays;
import java.util.Scanner;

public class arraywork {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); // this line is used for taking the input
      
        int []arr = new int[5];
        for(int i =0; i<arr.length; i++){ // from 9 to 12 we are using for loop to take inputs
            
            arr[i]= in.nextInt();  
        }
        for(int i =0; i<arr.length; i++){ // from 13 to 16 we are using for loop to prin t out the outputs
            
           System.out.print(arr[i]+ " ");  
        }
             System.out.println();
         for(int num:arr){                   // this is enhanced way to print out the outputs OR we can say that this loop type of loop is used to print each element in the array
        
             System.out.print(num+" ");
             
            }
         System.out.println(Arrays.toString(arr));
        // now we make an array of objects

        String[] str = new String[4];
         for(int i=0; i<str.length; i++ ){
             str[i]=  in.next();
    
         }
         System.out.println(Arrays.toString(str));


    }

}
