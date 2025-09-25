package lecture23;

public class binarySearch {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 67, 444};
        int target = 4;
        System.out.println(search(nums, target, 0, nums.length-1));
        
    }
    static int search(int[] nums, int target, int s, int e){
                if(s>e){
                    return -1;
                }         
                
                int mid = s + (e - s)/2;

                if(nums[mid] == target){
                    return mid;
                }

                if(target<nums[mid]){
                    return search(nums, target, s, mid -1);
                }
                
                    return search(nums, target, mid + 1, e);
                
    }
}
