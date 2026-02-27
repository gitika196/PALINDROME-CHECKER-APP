public class PalindromeCheckerApp {
    public static void main(String[] args) {

        String word = "level";

        char[] chars = word.toCharArray();

        int left  = 0;
        int right = chars.length - 1;

        boolean isPalindrome = true;

        while (left < right) {

            if (chars[left] != chars[right]) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        // Step 5: Display the result
        System.out.println("Word     : " + word);
        System.out.print  ("char[]   : [ ");
        for (int i = 0; i < chars.length; i++) {
            System.out.print(chars[i]);
            if (i < chars.length - 1) System.out.print(", ");
        }
        System.out.println(" ]");

        System.out.println("Pointers : left starts at index 0, right starts at index " + (chars.length - 1));
        System.out.println("Comparisons needed : " + (chars.length / 2) + " (N/2 = " + chars.length + "/2)");

        if (isPalindrome) {
            System.out.println("Result   : \"" + word + "\" IS a palindrome.");
        } else {
            System.out.println("Result   : \"" + word + "\" is NOT a palindrome.");
        }

    }
}
