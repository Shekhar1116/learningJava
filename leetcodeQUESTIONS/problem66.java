package leetcodeQUESTIONS;

import java.util.Arrays;

public class problem66 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
            System.out.println(Arrays.toString(plusOne(nums)));
        }
   
    static int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++; // just add 1 if not 9
                return digits;
            }
            digits[i] = 0; // carry over if digit was 9
        }

        // If all digits were 9, we need an extra digit at the start
        int[] newDigits = new int[n + 1];
        newDigits[0] = 1; // rest are already 0
        return newDigits;
    }
}

