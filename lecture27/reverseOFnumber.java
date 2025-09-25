package lecture27;

public class reverseOFnumber {

// FIRST WAY TO REVERSSE THE NUMBER

    static int sum = 0;
    static void revs(int n){
        if(n==0){
            return;
        }
        int rem = n%10;
        sum = sum * 10 + rem;
        revs(n/10);
    }

    // SECOND WAY TO REVERSE THE NUMBER

    static int revs2(int n){
        int digits = (int)(Math.log10(n)) + 1;
        return helper(n , digits);
    } 
    static int helper(int n, int digits){
        if(n % 10 == n){
            return n;
        }
        int rem = n % 10;
        return rem * (int)(Math.pow(10, digits-1)) + helper(n/10, digits-1);
    }
    public static void main(String[] args) {
        int n = 56789;
        System.out.println(revs2(n));
    }
}
