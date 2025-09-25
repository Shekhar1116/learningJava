package leetcodeQUESTIONS;

import java.util.ArrayList;
import java.util.List;

public class problem1431 {


    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> result = new ArrayList<>();
        int max = maximum(candies);  // find the current maximum once

        for (int candy : candies) {
            int updatedCandies = candy + extraCandies;
            result.add(updatedCandies >= max);
        }

        return result;
    }

    static int maximum(int[] candies) {
        int max = Integer.MIN_VALUE;
        for (int candy : candies) {
            if (candy > max) {
                max = candy;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] candies = {2, 3, 5, 1, 3};
        int extraCandies = 3;

        List<Boolean> result = kidsWithCandies(candies, extraCandies);
        System.out.println(result);  // Output: [true, true, true, false, true]
    }
}

    
