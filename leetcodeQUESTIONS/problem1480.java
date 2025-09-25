package leetcodeQUESTIONS;

import java.util.Arrays;

public class problem1480 {
    public static void main(String[] args) {
        int[] nums ={ 1, 2, 3, 4};
        System.out.println(Arrays.toString(runningSum(nums)));
    }
    static int [] runningSum(int[]nums){
        int[] ans = new int[nums.length];
        int i =0;
        while(i<nums.length){
            for(int j = 0; j<=i; j++){
                ans[i] = ans[i]+nums[j];
            }
            i++;
        }
        return ans;
    }
}
