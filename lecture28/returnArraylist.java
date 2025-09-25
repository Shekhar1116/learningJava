package lecture28;

import java.util.ArrayList;

public class returnArraylist {
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4,4,8};
        int target = 4;
      System.out.println(findingAllINdex(arr, target, 0));

    }
    // return an arraylist
    // first way to return it

    static ArrayList<Integer> list = new ArrayList<>();
    static void search(int[] arr, int target, int index){
        if(index == arr.length){
            return ;
        }
        if(arr[index] == target){
            list.add(index);
        }
         search(arr, target, index+1);
    }

    // Second way to return it
    // In this method we actually passing the arraylist in the arguement 
   
    static ArrayList<Integer> find(int[] arr, int target, int index,   ArrayList<Integer> list1){
    if(index == arr.length){
    return list1;
    }
    if(arr[index] == target){
        list1.add(index);
    }
    return find(arr, target, index+1, list1);
    }

    // Third way to return it
    // In this case we create an arraylist inside the body and don't pass it in the arguement 



    static ArrayList<Integer> findingAllINdex(int[] arr, int target, int index){
        ArrayList<Integer> list2 = new ArrayList<>();
        if (index == arr.length) {
            return list2;
        }



        // this will contain the answer for a particular function call

        
        if (arr[index] == target) {
            list2.add(index);
        }


       
       // this line used to add all the answers in a single list



        ArrayList<Integer> ans = findingAllINdex(arr, target, index+1);
        list2.addAll(ans);
        return list2;
    }

    
}
