package leetcodeQUESTIONS;

//      PROBLEM NUMBER 1295

// https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/?envType=problem-list-v2&envId=array
public class problem1295 {
    public static void main(String[] args) {
        int[] arr = {12, 345, 2, 6, 7896};
        int x=0;
       
        for(int i=0; i<arr.length; i++){
            int count =0;
            
            while(arr[i]>0){
               
                arr[i]=arr[i]/10;
                count+=1;
            }
              
            if(count/2==0){
                x+=1;
        }
            
            }
           System.out.println("The number even digit number is "+x);
    }

    /*SHORTCUT METHOD TO CHECK THE NUMBER OF DIGITS  
    
    static int find(int num){
        if(num<0){
        num = num * -1
        }
        return (int)(Math.log10(num)) + 1;
    }
    */ 

} 
