package lecture15;

public class floorOfNumber{
    public static void main(String[] args) {
        int[] arr={2, 3, 5, 9, 14, 16, 18};
        int target = 1;
    }
    static int floorOfNumber(int[] ar, int x){
        int start=0;
        int end=ar.length-1;
      
     if(x<ar[start]){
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
        return ar[end];
    }
    
}
