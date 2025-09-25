package lecture28;

import java.util.ArrayList;

public class linearSearch {
   public static void main(String[] args) {
    int[] arr = {3, 2, 1, 18, 1, 1, 1, 9};
    int target = 1;
    System.out.println(linearSearch(arr, target, 0));
    findAllIndex(arr, target, 0);
    System.out.println(list);
   } 
   static boolean linearSearch(int[] arr, int target, int index){
    if(index==arr.length){
        return false;
    }

   return arr[index]==target || linearSearch(arr, target, index+1 );

   }
   static ArrayList<Integer> list = new ArrayList<>();
   static void findAllIndex(int[] arr, int target, int index){
    if(index == arr.length){
        return ;
    }
    if(arr[index]==target){
        list.add(index);
    }
     findAllIndex(arr, target, index+1);
   }

   
}
