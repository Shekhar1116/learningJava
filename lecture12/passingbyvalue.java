package lecture12;
import java.util.Arrays;
import java.util.Scanner;
public class passingbyvalue {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
        int[] arr=new int[5];
       for(int i= 0; i<arr.length; i++){
        arr[i]=in.nextInt();
       }
       System.out.println(Arrays.toString(arr));

       //  NOW THE CALLING THE FUNCTION TO CHANGE THE VALUE OF INDEX 3
       change(arr);
        System.out.println(Arrays.toString(arr));
    }
    
      // Function declaration:--

    static void change(int[] num){
        // lets we have to change the value of index 3 = 10
    
        num[3]=10;

    }
}
