package leetcodeQUESTIONS;

import java.util.ArrayList;

// Q : YOU ARE GIVEN A DICE AND ALSO GIVEN A TARGET NUMBER. 
// USING THE DICE'S NUMBERS YOU HAVE TO PRINT ALL THE POSSIBLE COMBINATIONS TO GET THE TARGET Value.


public class diceTarget {
    public static void main(String [] args){
        // diceComb("", 4);
       System.out.println(diceRet("", 4)); 
    }
    static void diceComb(String p, int target){
        if(target == 0){
            System.out.println(p);
            return;
        }
        for(int i = 1; i <= 6 && i <= target; i++){
            diceComb(p + i, target - i);
        }
    }

    static ArrayList<String> diceRet(String p, int target){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for(int i = 1; i <= 6 && i <= target; i++){
           list.addAll(diceRet(p + i, target - i));
        }
        return list;
    }
}
