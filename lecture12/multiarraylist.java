package lecture12;

import java.util.Scanner;
import java.util.ArrayList;
public class multiarraylist {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();

        // FIRST OF ALL WE HAVE TO ADD THE NUMBER OF LIST AS PER REQUIRED


        for(int i=0; i<3; i++){
            arr.add(new ArrayList<>());
        }

            // NOW WE WILL ADD ELEMENT INTO IT

            for(int i=0; i<3; i++){
                for(int j=0; j<2; j++){
                    arr.get(i).add(in.nextInt());
                }
            }
         System.out.println(arr);
    }
}
