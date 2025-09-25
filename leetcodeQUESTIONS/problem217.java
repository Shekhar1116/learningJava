package leetcodeQUESTIONS;

import java.util.HashSet;

public class problem217 {
    public static void main(String[] args) {
        
    }
static boolean containsDuplicate(int[] nums){

 {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                   return true;
            }
            seen.add(num);
        }
        return false;
    }
}

}



