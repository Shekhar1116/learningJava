package lecture13;

import java.util.Arrays;
import java.util.Scanner;

public class searchInRange {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("Enter the array: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=in.nextInt();
        }
        
        System.out.print("enter the first index: ");
        int start = in.nextInt();
        System.out.print("enter the end index: ");
        int end = in.nextInt();
        System.out.print("Enter the target: ");
        int tar = in.nextInt();
        range(arr, tar,  start, end);
       
    }

    static void range(int[] ar,int target, int str, int  en){
        if(ar.length<en){
            System.out.println("beyond range");
        }
        for(int i=str; i<en; i++){
            if(ar[i]==target){
                System.out.println("found");
            }
        } 
    }
}