package lecture13;

import java.util.Scanner;

public class MINnumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("Enter the array: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=in.nextInt();
        }
         minterm(arr);
        
        
    }

    static void minterm(int []ar){
        int m = ar[0];
        if(ar.length==1){
            System.out.println("The minimum number is : "+ ar[0]);
        }
        for(int i=1; i<ar.length; i++){
            if(m>ar[i]){
                m=ar[i];
            }
        }
        System.out.println("The minimum number is : "+m);

    }
}
