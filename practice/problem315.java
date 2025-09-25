package practice;

import java.util.ArrayList;
import java.util.List;

public class problem315 {
    public static void main(String[] args) {
        int[] nums = {5, 2, 6, 1};
    
     List<Integer> list = countSmaller(nums);
     System.out.println(list);

    }
     static List<Integer> countSmaller(int[] nums) {
       List<Integer> list = new ArrayList<>(); 
       int i = 0;
       int j = 1;
      
       while(i < nums.length){ 
        int count = 0;
        while(j < nums.length){
            if(nums[i] > nums[j]){
                count = count + 1;
            }else{
                j++;
            }
        }
        list.add(count);
        i++;
       }
       return list;
    }
}
