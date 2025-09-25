package leetcodeQUESTIONS;

// PROBLEM NUMBER 1095  :-----

//https://leetcode.com/problems/find-in-mountain-array/

public class problem1095 {
    public static void main(String[] args) {
      int[] arr= {1, 2, 3, 4, 5, 3, 2, 1};
      int target = 3;
      int ans = findInMountainArray(arr, target);
      System.out.println(ans);
    }
    static int findInMountainArray(int[] mountainArr, int target) {
        int peak = peakElement(mountainArr);
        int firsttry= orderAgnosticBinarSearch(mountainArr, target, 0, peak, true);
        if(firsttry!=-1){
            return firsttry;
        }else{
            return orderAgnosticBinarSearch(mountainArr, target, peak+1, mountainArr.length-1, false);
        }
    }

    static int peakElement(int[] arr){
        int start = 0; 
        int end = arr.length-1;
        while(start<end){
            int mid = start + (end - start)/2;
            if(arr[mid]<arr[mid+1]){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return start;
    }

    static int orderAgnosticBinarSearch(int []arr, int target, int start, int end, boolean ascending){
        while(start<=end){
            int mid = start+(end-start)/2;

            if(target==arr[mid]){
                return mid;
            }
            if(ascending){
                if(target<arr[mid]){
                    end = mid-1;
                }else{
                    start = mid+1;
                }
            }else{
                if(target<arr[mid]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }
        }
        return -1;
    }

}
