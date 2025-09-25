package leetcodeQUESTIONS;

public class rotationCount {
 public static void main(String[] args) {
    int[] arr ={13, 15, 18, 2, 3, 6, 12};
    System.out.println(rotationCount(arr));

 }  
 static int rotationCount(int[] arr){
    int pivot=pivotPoint(arr);
  
    return pivot+1;
 }
    
 static int pivotPoint(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;

        // 4 cases over here 


            if(mid< end && arr[mid]>arr[mid+1]){
               return mid;
            }else if(mid>start && arr[mid]<arr[mid-1]){
               return mid-1;
            }else if(arr[start]>=arr[mid]){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }
}
