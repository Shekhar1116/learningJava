package leetcodeQUESTIONS;

public class problem1608 {
    public static void main(String[] args) {
        int[] nums = {0,0};
        int ans =specialArray(nums);
        System.out.println(ans);
    }


   static  int specialArray(int[] nums) {
       int pivot = pivotPoint(nums);
      return nums.length-pivot;
    }


    static int pivotPoint(int[] nums){
         int x = nums.length;
        int start =0;
        int end = nums.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(x==nums[mid]){
                return x;
            }else if(x>nums[mid]){
                start = mid+1;
            }else if(x<nums[mid]){
                end = mid-1;
            }
        }return start;
    }
}
