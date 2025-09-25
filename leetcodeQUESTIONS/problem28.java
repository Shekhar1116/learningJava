package leetcodeQUESTIONS;

public class problem28 {
    public static void main(String[] args) {
        String hayshaystack = "sadbutsad";
        String needle = "sad";
        System.out.println(strStr(hayshaystack, needle));

    }
    static int strStr(String haystack, String needle) {
        String[] first = haystack.split(" ");
        String[] second = needle.split(" ");
       int start = 0;
       int end = needle.length();
       while(start <= end){
        if(first[start] == second[start]){
            start++;
        }else{
            start++;
            end++;
        }
       }
       return start-3;
}
}
