package lecture28;

public class trianglePattern {
    public static void main(String[] args) {
       
        int col = 0;
        int row = 4;
        pattern( row, col);
    }
    static void pattern(int row , int col){
        if(row == 0){
           return;
        }
        if(row > col){
            System.out.print("*");
            pattern(row, col+1);    
        }else{
            System.out.println();
            pattern( row - 1, 0);
        }
       
    }
}
