package lecture25;


import java.util.Scanner;

public class evenORodd {
    public static void main(String[] args) {
        try (Scanner in = new Scanner (System.in)) {
            int n = in.nextInt();
            System.out.println(isODD(n));
        }
    }
    static boolean isODD(int n){
        return (n & 1) == 1 ;
    }
}
 