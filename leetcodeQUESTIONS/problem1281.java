package leetcodeQUESTIONS;

public class problem1281 {
    public static void main(String[] args) {
        int n = 234;
        
        System.out.println(subtractProductAndSum(n));
    }
    static  int subtractProductAndSum(int n) {
      int subtract = product(n)-sum(n);
      return subtract;
    }
    static int product(int n){
        int prod=1;
        while(n>0){
            int rem = n%10;
            prod = prod*rem;
            n=n/10;

        }
        return prod;
    }
    static int sum(int n){
        int add = 0;
        while(n>0){
            int x = n%10;
            add = add+x;
            n/=10;
        }
        return add;
    }

}
