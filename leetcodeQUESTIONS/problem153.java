package leetcodeQUESTIONS;

// PROBLEM NUMBER 153 :------

// https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/


public class problem153 {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3};
       System.out.println(findMin(nums));
    }
    static int findMin(int[] nums) {
        int pivot = pivotPoint(nums);
        if(pivot==nums.length){
            return nums[0];
        } else {
            return nums[pivot+1]; 
        }

    }
   
     static int pivotPoint(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;

        // 4 cases over here 


            if(mid< end && arr[mid]>arr[mid+1]){
               return mid;
            }else if(mid>start && arr[mid]<arr[mid-1]){
               return mid-1;
            }else if(arr[start]>=arr[mid]){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }
}
