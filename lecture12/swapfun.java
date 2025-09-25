package lecture12;

import java.util.Arrays;
import java.util.Scanner;

public class swapfun {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int []arr=new int[5];
        for(int i=0; i<5; i++){
            arr[i]=in.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        System.out.print("enter the first index: ");
        int n1 =in.nextInt();

        System.out.print("enter the second index: ");
        int n2 =in.nextInt();

        swapping(arr, n1, n2);
        System.out.println(Arrays.toString(arr));

    }

    static void swapping(int[] swap , int a, int b){
        int temp=swap[a];
        swap[a]=swap[b];
        swap[b]=temp;

    }
}
