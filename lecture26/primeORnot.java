package lecture26;

public class primeORnot {
    public static void main(String[] args) {
        int n = 36;
        for(int i = 1; i<=n; i++){
            System.out.println((i + " " + isPrime(i)));
        }
    }
    static boolean isPrime (int x){
        if(x <= 1){
            return false;
        }
        int c = 2;
        while(c * c <= x){
            if(x % c == 0){
                return false;
            }
            c++;
        }
        return true;
    }
}
