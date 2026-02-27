public class PalindromeCheckerApp {
    public static void main(String[] args) {
 //uc2
        public static void main(String[] args) {

            // Step 1: Store the hardcoded string to be checked
            String word = "madam";

            // Step 2: Reverse the string by comparing characters from both ends
            boolean isPalindrome = true;
            int left = 0;
            int right = word.length() - 1;

            while (left < right) {
                if (word.charAt(left) != word.charAt(right)) {
                    isPalindrome = false;
                    break;
                }
                left++;
                right--;
            }

            // Step 3: Display the result on the console
            System.out.println("Word: " + word);
            if (isPalindrome) {
                System.out.println("\"" + word + "\" is a palindrome.");
            } else {
                System.out.println("\"" + word + "\" is NOT a palindrome.");
            }

            // Step 4: Program exits
        }
    }
}
