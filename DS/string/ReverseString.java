package string;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Venkata Krishna Repalle";

        //Reverse Using String Builder
        StringBuilder sb = new StringBuilder(str);
        System.out.println("Reversed String using StringBuilder: " + sb.reverse());

        //Reverse Using Char Array
        String reversedStr = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            reversedStr += str.charAt(i);
        }
        System.out.println("Reversed String using Char Array: " + reversedStr);    }
}
