package hashmap;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "Venkata Krishna Repalle";
        boolean[] charSet = new boolean[256]; // Assuming ASCII character set

        for (int i = 0; i < str.length(); i++) {
            int val = str.charAt(i);
            if (charSet[val]) {
                System.out.println("First Repeated Character: " + str.charAt(i));
                return;
            }
            charSet[val] = true;
        }
        System.out.println("No Repeated Characters Found");
        /*
        Time Complexity: O(n), where n is the length of the string. We traverse the string once.
        Space Complexity: O(1), as the size of the boolean array is constant (256 for ASCII).
         */
    }
}
