package lecture32;

public class removeString {
    public static void main(String[] args) {
        String str = "my namde is Shashank. I love to eat apple banana .";
        System.out.println(skipApple(str));
    }
    static String skipApple(String strr){
       if(strr.isEmpty()){
        return "";
       } 

       if(strr.startsWith("apple")){
        return skipApple(strr.substring(5));
       }else{
        return strr.charAt(0) + skipApple(strr.substring(1));
       }
    }
}
 