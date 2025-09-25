package leetcodeQUESTIONS;

// PROBLEM NUMBER 33 :---

//https://leetcode.com/problems/search-in-rotated-sorted-array/description/


public class problem33 {
    public static void main(String[] args) {
        int[] arr={4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.println(Search(arr, target));
    }


    static int Search(int[] nums, int target ){
        int pivot = pivotPoint(nums);
        //if you are not getting the pivot then it means thr array is not rotated
        if(pivot == -1){
        // just do normal binary search
            return binarySearch(nums, target,0, nums.length-1);
        }
            if(nums[pivot]==target){
                return pivot;
            }

            if(target>=nums[0]){
             return binarySearch(nums, target, 0, pivot-1);   
            }
           return binarySearch(nums, target, pivot+1, nums.length-1); 
        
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
    static int binarySearch(int[] nums, int target, int start , int end){
        
        while(start<=end){
            int mid = start + (end - start)/2;
            if(target == nums[mid]){
                return mid;
            }
            else if(target<nums[mid]){
                end = mid-1;
            }else if (target>nums[mid]) {
                start = mid+1;
            }
        }
        return -1;
    
    }
}

