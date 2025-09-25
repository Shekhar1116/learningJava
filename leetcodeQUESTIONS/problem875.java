package leetcodeQUESTIONS;

import java.util.Arrays;

public class problem875 {
    public static void main(String[] args) {
        int[] piles ={3, 6, 7, 11};
        int h = 8;
        System.out.println(minEatingSpeed(piles, h));
    }
    static int minEatingSpeed(int[] piles, int h) {
      int min = 1;
      int max = Arrays.stream(piles).max().getAsInt();
     
      while(min < max){
        int mid  = min + (max -min)/2;
        int hours =0;
        for(int i = 0; i<piles.length; i++){
            hours +=(max - min)/2;
        }
        if(hours<=h){
            min= mid + 1;
        }else{
            max= mid - 1;
        }
      }
      return min;
    }
    
}
