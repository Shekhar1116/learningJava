package leetcodeQUESTIONS;

import java.util.Arrays;
import java.util.stream.Collectors;

public class problem179 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
       String result = Arrays.stream(arr)
                      .mapToObj(String::valueOf)
                      .collect(Collectors.joining());
                      System.out.println(result);
    }
}
