package leetcodeQUESTIONS;

public class problem69 {
    public static void main(String[] args) {
        int x = 8;
        int ans  = mySqrt(x);
        System.out.println(ans);
    }
    static int mySqrt(int x){
        int squreroot = (int) Math.sqrt(x);
        return squreroot;
    }
}
