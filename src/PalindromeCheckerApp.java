public class PalindromeCheckerApp {
    public static void main(String[] args) {

        // Step 1: Store the hardcoded string to be checked
        // String is immutable — once created, its value cannot be changed.
        // Any modification produces a brand-new String object in memory.
        String original = "racecar";

        // Step 2: Reverse the string using a for loop
        // We iterate from the last index down to 0,
        // appending each character to 'reversed' via concatenation (+).
        // NOTE: Each use of (+) creates a new String object because
        // String is immutable — this is intentional here for learning purposes.
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            // Concatenation builds a new String object on every iteration
            reversed = reversed + original.charAt(i);
        }

        // Step 3: Compare original and reversed strings
        // equals() compares the actual character content of both strings.
        // Using (==) would compare memory references, not values — incorrect here.
        boolean isPalindrome = original.equals(reversed);

        // Step 4: Display the result on the console
        System.out.println("Original : " + original);
        System.out.println("Reversed : " + reversed);

        if (isPalindrome) {
            System.out.println("Result   : \"" + original + "\" IS a palindrome.");
        } else {
            System.out.println("Result   : \"" + original + "\" is NOT a palindrome.");
        }

        // Step 5: Program exits
    }
}
