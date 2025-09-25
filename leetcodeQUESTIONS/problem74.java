package leetcodeQUESTIONS;

// PROBLEM NUMBER 74 :---

// https://leetcode.com/problems/search-a-2d-matrix/description/

public class problem74 {
    public static void main(String[] args) {
        int [][] matrix = {
                        {1,3,5,7},
                        {10,11,16,20},
                        {23,30,34,60}
    };
    int target = 31;
    System.out.println(searchMatrix(matrix, target));
    
    }
    static  boolean searchMatrix(int[][] matrix, int target){
        int check = search(matrix, target);
        if(check==1){
            return true;
        } return false;

    }
 static int search(int[][]matrix, int target){
    int r=0;
       int c=matrix[0].length-1;
       while(r<matrix.length&&c>=0){
        if(matrix[r][c] == target){
            return 1;
        }else if(matrix[r][c]<target){
            r++;
        }else{
            c--;
        }
       } 
       return -1;
 }
}
