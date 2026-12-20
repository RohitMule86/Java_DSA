package Ch13Recursion;

public class permutaionsOfAString {

    public static void printPermutations(String ans, String s){
        if (s.length() == 0){
            System.out.print(ans+" ");
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            String left = s.substring(0,i); //concept: We need substring from 0 to i-1 but we've written the substring(0,i) which means it gives the substring from 0 to i-1
            String right = s.substring(i+1);
            printPermutations(ans+ch,left+right);
        }
    }

    public static void main(String[] args) {
        // Finding all permutations of an string given all elements of the string are
        //unique.
        String s = "abc";
        printPermutations("",s);
    }
}
