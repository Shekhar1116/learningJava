package lecture15;

public class ceilingOfnumber {
    // MUST READ:   CEILING OF A NUMBER IS THE NUMBER WHICH IS THE SMALLEST NUMBER WHICH IS GREATER OR EQUAL TO THE TARGET NUMBER
    public static void main(String[] args){
        int[] arr={1, 2, 6, 8, 9};
        int target=5;
        int ans = ceilingOfNumber(arr, target);
        System.out.println(ans);
    }
    static int ceilingOfNumber(int[]ar, int x){
        int start=0;
        int end=ar.length-1;
        if(x>ar[ar.length-1]){
            return -1;
        }
        while(start<=end){
            int mid = start + (end-start)/2;
            if(x==ar[mid]){
                return mid;
            }
            else if(x>ar[mid]){
                start = mid + 1;
            }else{
                end = mid - 1;
            }    
        }
        return ar[start];
    }
}
