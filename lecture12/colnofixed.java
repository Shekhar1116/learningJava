package lecture12;

import java.util.Scanner;

// IN THIS WE WILL LEARN WHEN WE DON'T KNOW THE SIZE OF THE COLUMN

public class colnofixed {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[][] arr= {
            {1, 2, 3, 4},
            {5, 6},
            {8, 9, 0}
        };
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }

       
    }
    
}
