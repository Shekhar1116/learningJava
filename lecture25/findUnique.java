package lecture25;

public class findUnique {
    public static void main(String[] args) {
       int[] nums = {2, 3, 3, 4, 2, 6, 4}; 
       System.out.println(ans(nums)); 
    }
static int ans(int[] nums){
    int unique = 0;

    for(int a : nums){
        unique ^= a;  
    }

    return unique;
}
}
