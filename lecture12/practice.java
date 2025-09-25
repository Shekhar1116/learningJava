package lecture12;

import java.util.Scanner;
import java.util.ArrayList;

public class practice {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);


        // ArrayList<Integer> arr = new ArrayList<>();
        // for(int i=0; i<=10; i++){
        //     arr.add(i=in.nextInt());
        // }
        // System.out.println(arr);
        // // arr.add(2,99);
        // // System.out.println(arr);
        // // arr.set(2, 99);
        // // System.out.println(arr);
        //     int a = 10;
        // arr.removeAll(arr);
        

        // THIS FUNCTION IS FOR MULTI-DIMENSIONAL ARRAYS

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for(int i =0; i<3; i++){
            arr.add(new ArrayList<>());

        }
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                arr.get(i).add(in.nextInt());
            }           
        }
        // System.out.println(arr);
        for(int i=0; i<1; i++){ 
            
            for(int j=0; j<3; j++){
               System.out.println(arr.get(j));
             }
        }



    }
}
