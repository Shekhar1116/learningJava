package lecture12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();


        // METHOD 1::  TO GIVE OR ADD AN ELEMENT IN THE LIST 

        list.add(40);
        list.add(30);
        System.out.println(list);


//  IN THIS LINE WE REVERSED THE ARRAY BY USING LIST.REVERSED() FUNCTION


       System.out.println(list.reversed());


// WRITE A PROGRAM TO REVERSE AND ARRAY 

        ArrayList<Integer> arr=new ArrayList<>();
        System.out.print("number of element in array: ");
        int n = in.nextInt();
        for(int i= 0; i<=n; i++){
            arr.add(i=in.nextInt());
        }
        System.out.println(arr);

        //  AN OTHER WAY TO PRINT THE ELEMNT OF ARRAY

        // for(int i= 0; i<=n; i++){
        //     System.out.println(arr.get(i));   // i = to pass the index to get the element at that particular index
        // }

        System.out.println(arr.reversed());
       
    }
}
