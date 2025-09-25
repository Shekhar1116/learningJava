package lecture14;

public class obs {
    public static void main(String [] args){
        int [] arr = {100,94, 95, 90, 4, 3, 2, 1};
        int target = 90;
        int ans = search(arr, target);
        System.out.println(search(arr, target));
        
    }
    static int search(int[] ar, int x){
        int start = 0;
        int end = ar.length-1;

        // HERE WE CHECK WHETHER THE ARRAY IS ASCENDINGOR DESCENDING ORDER

        boolean isASC=ar[start]<ar[end];

        while(start<=end){
            int mid = start+(end-start)/2;

        // THIS CONDITION IS TRUE FOR BOTH ASCENDING AND DESCENDING
            if(x==ar[mid]){
                return mid;
            }


            if(isASC){
                if(x<ar[mid]){
                     end = mid -1;
                }else {start=mid+1;
                }
                 }else{
                    if(x<ar[mid]){
                     start = mid +1;
                }else {
                    end=mid-1;
                }
            }
         }return -1;

            }
             

        }
       
    

