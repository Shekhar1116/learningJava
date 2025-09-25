package lecture13;

import java.util.Arrays;
import java.util.Scanner;

public class searchIn2D {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
        int[][] arr = new int[3][3];
        System.out.print("Enter the array's element: ");
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=in.nextInt();
            }
        }
        for (int[] element : arr)
            System.out.println(Arrays.toString(element));

       

        System.out.print("Enter the target element: ");
        int target = in.nextInt();
        int[] ans =search(arr, target);
        System.out.println(Arrays.toString(ans));

    }
    static int[] search(int[][] ar, int x){
        for(int i=0; i<ar.length; i++){
            for(int j=0; j<ar[i].length; j++){
                if(ar[i][j]==x){
                    return new int[]{i, j};
                }
                
                
            }
            
        }return new int[]{-1, -1};
    }

}
