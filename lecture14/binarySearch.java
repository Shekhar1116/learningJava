package lecture14;

public class binarySearch {
    public static void main(String[] args) {
        int[] arr={2, 4, 6, 9, 11, 12, 14, 20, 36, 48, 54};
        int target =20;
        
        System.out.println( binarySearch(arr, target));
    }
    static int  binarySearch(int[] ar, int x){
         int start=0;
         int end = ar.length-1;
         
         while(start<=end){
      //      int mid=(start+end)/2; but sometime it exceed the int range thats why we use another formula for doing the same things 

            int mid = start+(end-start)/2;
           if(x<ar[mid]){
             end =mid -1;   
           } else if(x>ar[mid]){
            start = mid+1;
           }else{
            return mid;
           }
         }
         return -1;
    }
}
