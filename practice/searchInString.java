package practice;

import java.util.Scanner;

public class searchInString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter the string: ");
        String given = in.next();
        System.out.print("Enter the character: ");
        char target = in.next().charAt(0);
        
        System.out.println(search(given, target));
    }
    static boolean search(String given, char target){
            if(given.length()==0){
                return false;
            }
            for(int i=0; i<given.length(); i++){
                if(target == given.charAt(i)){
                    return true;
                }
            }
            return false;

    }

}
// import java.util.Scanner;

// public class CharInput {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         System.out.print("Enter a character: ");
//         char ch = scanner.next().charAt(0);  // Read first character of input

//         System.out.println("You entered: " + ch);

//         scanner.close();
//     }
// }

