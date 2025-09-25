package lecture12;

import java.util.Arrays;
import java.util.Scanner;

public class multidimensionalarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] arr = new int[3][3];
        for(int i = 0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=in.nextInt();
            }
        }


        //  METHOD 1:: FOR OUTPUT::----


        for(int i = 0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
        }

        // METHOD 2 :: FOR THE OUTPUT OF 2D ARRAT::------

        for(int i= 0; i<arr.length;i++){
            System.out.println(Arrays.toString(arr[i]));
        }

        // METHOD 3:: FOR THE OUTPUT OF 2D ARRAY::----

        for(int[] a: arr){
            System.out.println(Arrays.toString(a));
        }

       

    }
}
